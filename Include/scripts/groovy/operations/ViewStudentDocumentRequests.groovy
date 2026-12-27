package operations

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling

import io.cucumber.java.en.When
import io.cucumber.java.en.Then

class ViewStudentDocumentRequests {

    @When("I navigate to my documents")
    def navigateToDocuments() {

        WebUI.waitForElementClickable(
            findTestObject('Page_ATLAS/a_Documents-f23'),
            10,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.click(
            findTestObject('Page_ATLAS/a_Documents-f23')
        )
    }

    @Then("I can view my document requests")
    def verifyDocumentRequests() {

        WebUI.waitForElementVisible(
            findTestObject('Page_ATLAS/h1_Documents-f23'),
            10,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.verifyElementVisible(
            findTestObject('Page_ATLAS/h1_Documents-f23')
        )

        WebUI.verifyElementVisible(
            findTestObject('Page_ATLAS/section_MyRequests-f23')
        )

        WebUI.waitForElementVisible(
            findTestObject('Page_ATLAS/table_MyRequests-f23'),
            10,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.verifyElementVisible(
            findTestObject('Page_ATLAS/table_MyRequests-f23')
        )
    }
}