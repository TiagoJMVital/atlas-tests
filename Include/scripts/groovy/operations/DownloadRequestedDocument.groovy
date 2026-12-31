
package operations

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.util.KeywordUtil

import io.cucumber.java.en.When
import io.cucumber.java.en.Then

import org.openqa.selenium.WebElement

class DownloadRequestedDocument {

    String documentName
    String reference

    Set<String> referencesBefore = [] as Set
    Set<String> filesBefore = [] as Set

    File downloadDirectory = new File(
        System.getProperty('user.home'), 'Downloads'
    )

    def object(String name, Map variables = [:]) {
        return findTestObject(
            "Page_ATLAS/${name}-f56", variables
        )
    }

    def requestObject(String name) {
        return object(name, ['reference': reference])
    }

    Set<String> getReferences() {

        if (!WebUI.waitForElementPresent(
            object('span_RequestReferences'),
            3,
            FailureHandling.OPTIONAL
        )) {
            return [] as Set
        }

        return WebUI.findWebElements(
            object('span_RequestReferences'), 10
        ).collect {
            it.getText().trim()
        } as Set
    }

    Set<String> getDownloadedFiles() {

        return (downloadDirectory.listFiles() ?: [])
            .findAll {
                it.isFile()
            }
            .collect {
                it.getName()
            } as Set
    }

    @When("I navigate to the documents page")
    def navigateToDocuments() {

        WebUI.waitForElementClickable(
            object('a_Documents'), 10
        )

        WebUI.click(object('a_Documents'))

        WebUI.waitForElementVisible(
            object('cards_Documents'), 10
        )
    }

    @When("I randomly select and request a non-free document")
    def requestNonFreeDocument() {

        referencesBefore = getReferences()

        List<WebElement> names = WebUI.findWebElements(
            object('h3_DocumentName'), 10
        )

        List<String> paidDocuments = []

        names.each { element ->

            String name = element.getText().trim()

            String fee = WebUI.getText(
                object(
                    'strong_DocumentFee',
                    ['documentName': name]
                )
            ).trim()

            if (fee.contains('€') &&
                fee.replaceAll('[^0-9]', '')
                   .replaceAll('0', '').length() > 0) {

                paidDocuments.add(name)
            }
        }

        assert !paidDocuments.isEmpty() :
            'No paid documents were found.'

        documentName = paidDocuments[
            new Random().nextInt(paidDocuments.size())
        ]

        KeywordUtil.logInfo(
            "Selected document: ${documentName}"
        )

        WebUI.click(
            object(
                'button_RequestDocumentType',
                ['documentName': documentName]
            )
        )

        WebUI.waitForElementVisible(
            object('select_RequestPurpose'), 10
        )

        WebUI.selectOptionByLabel(
            object('select_RequestPurpose'),
            'Employment',
            false
        )

        WebUI.click(
            object('button_RequestDocument')
        )
    }

    @Then("a new document request should be created")
    def verifyNewRequest() {

        WebUI.waitForElementVisible(
            object('div_DocumentRequestSuccess'), 10
        )

        WebUI.waitForElementVisible(
            object('section_MyRequests'), 10
        )

        Set<String> newReferences = [] as Set

        for (int i = 0; i < 10; i++) {

            newReferences =
                getReferences() - referencesBefore

            if (!newReferences.isEmpty()) {
                break
            }

            WebUI.delay(1)
        }

        assert newReferences.size() == 1 :
            "Expected one new request: ${newReferences}"

        reference = newReferences.first()

        KeywordUtil.logInfo(
            "New request reference: ${reference}"
        )

        WebUI.verifyElementPresent(
            requestObject('row_DocumentRequest'), 10
        )

        String rowText = WebUI.getText(
            requestObject('row_DocumentRequest')
        )

        assert rowText.contains(documentName) :
            'The new request does not match the selected document.'
    }

    @Then("the requested document should be awaiting payment")
    def verifyAwaitingPayment() {

        WebUI.verifyElementText(
            requestObject('span_RequestStatus'),
            'Awaiting payment'
        )
    }

    @Then("the payment button should be enabled")
    def verifyPaymentEnabled() {

        WebUI.verifyElementClickable(
            requestObject('button_PayDocument')
        )
    }

    @Then("the download button should be disabled")
    def verifyDownloadDisabled() {

        WebUI.verifyElementPresent(
            requestObject('button_DownloadDocument'), 10
        )

        WebElement downloadButton =
            WebUI.findWebElement(
                requestObject('button_DownloadDocument'), 10
            )

        assert !downloadButton.isEnabled() :
            'Download must be disabled before payment.'
    }

    @When("I complete the simulated payment for the requested document")
    def completePayment() {

        WebUI.click(
            requestObject('button_PayDocument')
        )

        WebUI.waitForElementVisible(
            object('text_SimulatedPayment'), 10
        )

        WebUI.waitForElementClickable(
            object('button_ConfirmPayment'), 10
        )

        WebUI.click(
            object('button_ConfirmPayment')
        )
    }

    @Then("the payment success message should be displayed")
    def verifyPaymentSuccess() {

        WebUI.waitForElementVisible(
            object('div_PaymentSuccess'), 10
        )

        WebUI.verifyElementVisible(
            object('div_PaymentSuccess')
        )
    }

    @Then("the requested document status should be Ready")
    def verifyReadyStatus() {

        WebUI.verifyElementText(
            requestObject('span_RequestStatus'),
            'Ready'
        )
    }

    @Then("the payment button should no longer be present")
    def verifyPaymentButtonRemoved() {

        WebUI.verifyElementNotPresent(
            requestObject('button_PayDocument'), 5
        )
    }

    @Then("the download button should be enabled")
    def verifyDownloadEnabled() {

        WebUI.verifyElementClickable(
            requestObject('button_DownloadDocument')
        )
    }

    @When("I download the requested document")
    def downloadDocument() {

        assert downloadDirectory.isDirectory() :
            "Downloads directory not found: ${downloadDirectory}"

        filesBefore = getDownloadedFiles()

        WebUI.click(
            requestObject('button_DownloadDocument')
        )
    }

    @Then("the requested document should be successfully downloaded")
    def verifyDownloadedDocument() {

        File downloadedFile = null

        String expectedName = documentName
            .toLowerCase()
            .replaceAll('[^a-z0-9]', '')

        for (int i = 0; i < 30; i++) {

            File[] files =
                downloadDirectory.listFiles() ?: []

            downloadedFile = files.find { file ->

                String name = file.getName().toLowerCase()

                String normalizedName = name
                    .replaceAll('\\.pdf$', '')
                    .replaceAll('[^a-z0-9]', '')

                return file.isFile() &&
                    !filesBefore.contains(file.getName()) &&
                    name.endsWith('.pdf') &&
                    normalizedName.startsWith(expectedName) &&
                    file.length() > 0
            }

            if (downloadedFile != null) {
                break
            }

            WebUI.delay(1)
        }

        assert downloadedFile != null :
            "No new PDF downloaded for ${documentName}"

        String header = downloadedFile.withInputStream {
            stream ->
                byte[] bytes = new byte[5]
                int count = stream.read(bytes)

                return count == 5 ?
                    new String(bytes, 'US-ASCII') : ''
        }

        assert header == '%PDF-' :
            'The downloaded file is not a valid PDF signature.'

        KeywordUtil.logInfo(
            "Downloaded file: ${downloadedFile.getName()}"
        )

        KeywordUtil.logInfo(
            "File size: ${downloadedFile.length()} bytes"
        )

        KeywordUtil.markPassed(
            "Document ${documentName}, reference ${reference}, downloaded successfully."
        )
    }
}
