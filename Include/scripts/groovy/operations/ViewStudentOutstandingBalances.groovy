package operations

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling

import io.cucumber.java.en.When
import io.cucumber.java.en.Then

class ViewStudentOutstandingBalances {

    @When("I navigate to my payments")
    def navigateToPayments() {

        WebUI.waitForElementClickable(
            findTestObject('Page_ATLAS/a_Payments-f24'),
            10,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.click(
            findTestObject('Page_ATLAS/a_Payments-f24')
        )
    }

    @Then("I can view my outstanding balances")
    def verifyOutstandingBalances() {

        WebUI.waitForElementVisible(
            findTestObject('Page_ATLAS/h1_Payments-f24'),
            10,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.verifyElementVisible(
            findTestObject('Page_ATLAS/h1_Payments-f24')
        )

        WebUI.verifyElementVisible(
            findTestObject('Page_ATLAS/heading_OutstandingBalances-f24')
        )

        WebUI.waitForElementVisible(
            findTestObject('Page_ATLAS/table_OutstandingBalances-f24'),
            10,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.verifyElementVisible(
            findTestObject('Page_ATLAS/table_OutstandingBalances-f24')
        )
    }
}