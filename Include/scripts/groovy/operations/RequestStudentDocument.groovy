
package operations

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.util.KeywordUtil

import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.Select

import io.cucumber.java.en.When
import io.cucumber.java.en.Then
import io.cucumber.java.en.And

class RequestStudentDocument {

    String selectedName
    String selectedFee
    String newReference

    Set<String> previousReferences = [] as Set

    def stop = FailureHandling.STOP_ON_FAILURE

    private void check(boolean condition, String message) {
        if (!condition) {
            KeywordUtil.markFailedAndStop(message)
        }
        KeywordUtil.logInfo(message)
    }

    private List<WebElement> getRequestRows() {
        return DriverFactory.getWebDriver().findElements(
            By.xpath("//section[@aria-labelledby='my-requests-title']//table/tbody/tr[td[2]]")
        )
    }

    private Set<String> getReferences() {
        return getRequestRows().collect {
            it.findElement(By.xpath("./td[1]")).getText().trim()
        } as Set
    }

    private WebElement getNewRow() {
        WebElement row = getRequestRows().find {
            it.findElement(By.xpath("./td[1]")).getText().trim() == newReference
        }

        check(row != null, "New document request row exists")

        return row
    }

    @When("I navigate to the documents page")
    def navigateToDocuments() {

        WebUI.waitForElementClickable(
            findTestObject('Page_ATLAS/a_Documents-f22'),
            15, stop
        )

        WebUI.click(
            findTestObject('Page_ATLAS/a_Documents-f22'),
            stop
        )

        WebUI.waitForElementVisible(
            findTestObject('Page_ATLAS/h1_Documents-f22'),
            15, stop
        )

        WebUI.waitForElementVisible(
            findTestObject('Page_ATLAS/section_RequestDocument-f22'),
            15, stop
        )
    }

    private void selectDocument(boolean freeDocument) {

        previousReferences = getReferences()

        List<WebElement> cards = WebUI.findWebElements(
            findTestObject('Page_ATLAS/cards_Documents-f22'),
            15
        )

        check(!cards.isEmpty(), "Document cards are available")

        WebElement selectedCard = cards.find { card ->

            String fee = card.findElement(
                By.xpath(".//div[@class='document-card__top']")
            ).getText().trim()

            String name = card.findElement(
                By.xpath(".//h3")
            ).getText().trim()

            WebElement requestButton = card.findElement(
                By.xpath(".//button[normalize-space()='Request']")
            )

            boolean correctType = freeDocument ?
                fee.equalsIgnoreCase("Free") :
                !fee.equalsIgnoreCase("Free")

            return correctType &&
                requestButton.isEnabled() &&
                requestButton.isDisplayed() &&
                (freeDocument || name == "Transcript of records")
        }

        check(selectedCard != null,
            "Suitable document is available")

        selectedName = selectedCard.findElement(
            By.xpath(".//h3")
        ).getText().trim()

        selectedFee = selectedCard.findElement(
            By.xpath(".//div[@class='document-card__top']")
        ).getText().trim()

        KeywordUtil.logInfo("Selected document: " + selectedName)
        KeywordUtil.logInfo("Selected fee: " + selectedFee)

        selectedCard.findElement(
            By.xpath(".//button[normalize-space()='Request']")
        ).click()

        WebUI.waitForElementVisible(
            findTestObject('Page_ATLAS/dialog_RequestDocument-f22'),
            15, stop
        )

        String dialogTitle = WebUI.getText(
            findTestObject('Page_ATLAS/h2_RequestDialog-f22')
        ).trim()

        check(dialogTitle == "Request: " + selectedName,
            "Correct request dialog is displayed")
    }

    @And("I select a paid document")
    def selectPaidDocument() {
        selectDocument(false)
    }

    @And("I select a free document")
    def selectFreeDocument() {
        selectDocument(true)
    }

    @And("I select a document request purpose")
    def selectPurpose() {

        WebUI.waitForElementVisible(
            findTestObject('Page_ATLAS/select_Purpose-f22'),
            15, stop
        )

        WebElement dropdown = WebUI.findWebElement(
            findTestObject('Page_ATLAS/select_Purpose-f22'),
            15
        )

        Select purposeSelect = new Select(dropdown)

        WebElement validOption = purposeSelect.getOptions().find {
            it.isEnabled() &&
            it.getAttribute("value")?.trim() &&
            !it.getText().trim().equalsIgnoreCase("Choose a purpose")
        }

        check(validOption != null,
            "A valid purpose option is available")

        purposeSelect.selectByValue(
            validOption.getAttribute("value")
        )

        KeywordUtil.logInfo(
            "Selected purpose: " + validOption.getText()
        )
    }

    @And("I submit the document request")
    def submitDocumentRequest() {

        WebElement submitButton = DriverFactory.getWebDriver()
            .findElement(By.xpath(
                "//dialog[@open]//button[normalize-space()='Request document']"
            ))

        check(submitButton.isEnabled(),
            "Request document button is enabled")

        submitButton.click()

        WebUI.waitForElementNotVisible(
            findTestObject('Page_ATLAS/dialog_RequestDocument-f22'),
            15, stop
        )
    }

    @Then("a new document request should appear in My requests")
    def verifyNewRequest() {

        Set<String> newReferences = [] as Set

        for (int attempt = 0; attempt < 15; attempt++) {

            newReferences = getReferences() - previousReferences

            if (!newReferences.isEmpty()) {
                break
            }

            WebUI.delay(1)
        }

        check(newReferences.size() == 1,
            "Exactly one new document request was created")

        newReference = newReferences.iterator().next()

        KeywordUtil.logInfo(
            "New request reference: " + newReference
        )
    }

    @And("the requested document name and fee should match the selected document")
    def verifyDocumentNameAndFee() {

        WebElement row = getNewRow()

        String actualName = row.findElement(
            By.xpath("./td[2]")
        ).getText().trim()

        String actualFee = row.findElement(
            By.xpath("./td[4]")
        ).getText().trim()

        check(actualName == selectedName,
            "Document name matches: " + actualName)

        check(actualFee == selectedFee,
            "Document fee matches: " + actualFee)
    }

    @And("the Pay button should be enabled")
    def verifyPayEnabled() {

        List<WebElement> buttons = getNewRow().findElements(
            By.xpath(".//button[normalize-space()='Pay']")
        )

        check(buttons.any {
            it.isDisplayed() && it.isEnabled()
        }, "Pay button is enabled for the paid document")
    }

    @And("the Download button should be disabled")
    def verifyDownloadDisabled() {

        List<WebElement> buttons = getNewRow().findElements(
            By.xpath(".//button[normalize-space()='Download']")
        )

        check(buttons.any {
            it.isDisplayed() && !it.isEnabled()
        }, "Download button is disabled for the paid document")
    }

    @And("the Pay button should not be available or enabled")
    def verifyPayUnavailable() {

        List<WebElement> buttons = getNewRow().findElements(
            By.xpath(".//button[normalize-space()='Pay']")
        )

        check(!buttons.any {
            it.isDisplayed() && it.isEnabled()
        }, "No active Pay button exists for the free document")
    }

    @And("the requested document status should be Ready")
    def verifyReadyStatus() {

        String status = getNewRow().findElement(
            By.xpath("./td[5]")
        ).getText().trim()

        check(status == "Ready",
            "Free document status is Ready")
    }

    @And("the Download button should be enabled")
    def verifyDownloadEnabled() {

        List<WebElement> buttons = getNewRow().findElements(
            By.xpath(".//button[normalize-space()='Download']")
        )

        check(buttons.any {
            it.isDisplayed() && it.isEnabled()
        }, "Download button is enabled for the free document")
    }
}
