package operations

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.util.KeywordUtil

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver

import io.cucumber.java.en.When
import io.cucumber.java.en.Then

class GenerateStudentPaymentDetails {

    @When("I navigate to the payments page for payment details")
    def navigateToPayments() {

        TestObject payments = new TestObject("Payments")

        payments.addProperty("xpath", ConditionType.EQUALS,
            "//a[@href='/student/payments']")

        assert WebUI.waitForElementClickable(payments, 10)

        WebUI.click(payments)
    }

    @Then("I can generate and verify payment details")
    def verifyPaymentDetails() {

        TestObject heading = new TestObject("Outstanding balances")

        heading.addProperty("xpath", ConditionType.EQUALS,
            "//h2[normalize-space()='Outstanding balances']")

        assert WebUI.waitForElementVisible(heading, 10)

        WebDriver driver = DriverFactory.getWebDriver()

        String rowsXPath =
            "//table[caption[normalize-space()='Outstanding balances']]//tbody/tr[td[4]]"

        int rowCount = driver.findElements(
            By.xpath(rowsXPath)).size()

        KeywordUtil.logInfo("Number of balance records: " + rowCount)

        if (rowCount == 0) {

            KeywordUtil.logInfo("No balance records available.")

            return
        }

        for (int i = 1; i <= rowCount; i++) {

            String rowXPath = "(" + rowsXPath + ")[" + i + "]"

            def row = driver.findElement(By.xpath(rowXPath))

            String status = row.findElement(
                By.xpath("./td[4]")).getText().trim()

            String expectedAmount = row.findElement(
                By.xpath("./td[3]")).getText().trim()

            def buttons = row.findElements(By.xpath(
                ".//button[normalize-space()='Get payment details' or normalize-space()='Show details']"
            )).findAll { it.isDisplayed() }

            if (buttons.isEmpty()) {

                assert status.equalsIgnoreCase("Paid") :
                    "Row " + i + " has no payment details button but its status is " + status

                KeywordUtil.logInfo("Row " + i + ": Paid")

            } else {

                buttons[0].click()

                TestObject paymentAmount =
                    new TestObject("Payment amount")

                paymentAmount.addProperty(
                    "xpath",
                    ConditionType.EQUALS,
                    "//dt[normalize-space()='Amount']/following-sibling::dd[1]"
                )

                assert WebUI.waitForElementVisible(
                    paymentAmount, 10)

String actualAmount = ""

for (int attempt = 0; attempt < 20; attempt++) {

    actualAmount = WebUI.getText(paymentAmount).trim()

    if (actualAmount == expectedAmount) {
        break
    }

    Thread.sleep(500)
}

WebUI.verifyEqual(actualAmount, expectedAmount)

                KeywordUtil.logInfo(
                    "Row " + i +
                    ": Expected amount = " + expectedAmount +
                    ", Actual amount = " + actualAmount
                )
            }
        }
    }
}