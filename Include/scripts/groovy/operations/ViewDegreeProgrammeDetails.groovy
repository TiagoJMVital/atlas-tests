
package operations

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject

import org.openqa.selenium.By
import org.openqa.selenium.WebElement

import io.cucumber.java.en.When
import io.cucumber.java.en.Then
import io.cucumber.java.en.And

import java.util.Collections

class ViewDegreeProgrammeDetails {

    private final String base = 'Page_ATLAS/'
    private final int timeout = 15

    private int totalDegrees = 0

    private TestObject obj(String name) {
        return findTestObject(base + name)
    }

    private List<WebElement> getDegreeRows() {
        return WebUI.findWebElements(
            obj('rows_DegreeProgrammes-f42'),
            timeout
        ) ?: []
    }

    @When("I navigate to the degree programmes page")
    def navigateToDegreeProgrammes() {

        WebUI.waitForElementClickable(
            obj('a_DegreeProgrammes-f42'),
            timeout,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.click(
            obj('a_DegreeProgrammes-f42')
        )

        WebUI.waitForElementVisible(
            obj('div_TotalDegreeProgrammes-f42'),
            timeout,
            FailureHandling.STOP_ON_FAILURE
        )
    }

    @Then("the degree programmes table is displayed")
    def verifyDegreeProgrammesTable() {

        WebUI.waitForElementVisible(
            obj('table_DegreeProgrammes-f42'),
            timeout,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.verifyElementVisible(
            obj('table_DegreeProgrammes-f42'),
            FailureHandling.STOP_ON_FAILURE
        )
    }

    @And("the number of degree programmes matches the total degree programmes count")
    def verifyDegreeProgrammesCount() {

        String countText = WebUI.getText(
            obj('div_TotalDegreeProgrammes-f42')
        ).trim()

        assert countText ==~ /\d+/ :
            "Invalid total degree programmes count: ${countText}"

        totalDegrees = countText.toInteger()

        List<WebElement> rows = getDegreeRows()

        int tableCount = rows.size()

        WebUI.comment(
            "Total degree programmes: ${totalDegrees}"
        )

        WebUI.comment(
            "Degree programmes in table: ${tableCount}"
        )

        assert tableCount == totalDegrees :
            "Count mismatch. Summary: ${totalDegrees}, Table: ${tableCount}"
    }

    @And("all degree programmes have an enabled View details button")
    def verifyAllViewDetailsButtons() {

        List<WebElement> rows = getDegreeRows()

        assert rows.size() == totalDegrees :
            "Degree programme count has changed."

        if (totalDegrees == 0) {

            WebUI.comment(
                "No degree programmes available. No buttons to validate."
            )

            return
        }

        rows.eachWithIndex { WebElement row, int index ->

            List<WebElement> buttons = row.findElements(
                By.xpath(
                    ".//td[@data-label='Actions']//button[normalize-space()='View details']"
                )
            )

            assert buttons.size() == 1 :
                "Row ${index + 1} does not contain exactly one View details button."

            assert buttons[0].isDisplayed() :
                "View details button is not visible in row ${index + 1}."

            assert buttons[0].isEnabled() :
                "View details button is disabled in row ${index + 1}."

            WebUI.comment(
                "Row ${index + 1}: View details button is visible and enabled."
            )
        }
    }

    @And("I can view and validate the details of four randomly selected degree programmes or all if fewer are available")
    def validateRandomDegreeProgrammes() {

        if (totalDegrees == 0) {

            WebUI.comment(
                "No degree programmes available for detail validation."
            )

            return
        }

        List<WebElement> rows = getDegreeRows()

        assert rows.size() == totalDegrees :
            "Degree programme count has changed."

        List<String> degreeCodes = []

        rows.each { WebElement row ->

            List<WebElement> codeElements = row.findElements(
                By.xpath(
                    ".//td[@data-label='Degree']//div[@class='admin-degree-name']/span"
                )
            )

            assert codeElements.size() == 1 :
                "Degree code is missing or ambiguous."

            String degreeCode = codeElements[0].getText().trim()

            assert !degreeCode.isEmpty() :
                "An empty degree code was found."

            degreeCodes.add(degreeCode)
        }

        assert degreeCodes.toSet().size() == degreeCodes.size() :
            "Duplicate degree codes were found."

        Collections.shuffle(degreeCodes)

        int numberToTest = Math.min(4, degreeCodes.size())

        List<String> selectedCodes = degreeCodes.take(numberToTest)

        WebUI.comment(
            "Randomly selected degree codes: ${selectedCodes}"
        )

        selectedCodes.each { String expectedCode ->

            WebUI.comment(
                "Validating degree programme: ${expectedCode}"
            )

            TestObject selectedButton = findTestObject(
                base + 'button_SelectedDegreeDetails-f42',
                ['degreeCode': expectedCode]
            )

            WebUI.waitForElementClickable(
                selectedButton,
                timeout,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.click(selectedButton)

            WebUI.waitForElementVisible(
                obj('h1_DegreeDetails-f42'),
                timeout,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.verifyElementVisible(
                obj('h1_DegreeDetails-f42'),
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.waitForElementVisible(
                obj('section_ProgrammeInformation-f42'),
                timeout,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.verifyElementVisible(
                obj('section_ProgrammeInformation-f42'),
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.waitForElementVisible(
                obj('dd_DegreeCodeDetails-f42'),
                timeout,
                FailureHandling.STOP_ON_FAILURE
            )

            String actualCode = WebUI.getText(
                obj('dd_DegreeCodeDetails-f42')
            ).trim()

            assert actualCode == expectedCode :
                "Degree code mismatch. Expected: ${expectedCode}, Actual: ${actualCode}"

            WebUI.comment(
                "Degree code successfully validated: ${actualCode}"
            )

            WebUI.waitForElementClickable(
                obj('btn_BackToDegreeProgrammes-f42'),
                timeout,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.click(
                obj('btn_BackToDegreeProgrammes-f42')
            )

            WebUI.waitForElementVisible(
                obj('table_DegreeProgrammes-f42'),
                timeout,
                FailureHandling.STOP_ON_FAILURE
            )
        }

        WebUI.comment(
            "Successfully validated ${numberToTest} degree programme(s)."
        )
    }
}
