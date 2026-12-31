
package operations

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.util.KeywordUtil

import org.openqa.selenium.By
import org.openqa.selenium.WebElement

import io.cucumber.java.en.When
import io.cucumber.java.en.Then
import io.cucumber.java.en.And

import java.util.Collections

class ViewCourseUnitDetails {

    private static final String BASE = 'Page_ATLAS/'
    private static final int TIMEOUT = 10
    private static final int SAMPLE_SIZE = 4

    private List<String> courseCodes = []

    @When("I navigate to the course units page")
    def navigateToCourseUnits() {

        def menu = findTestObject(
            BASE + 'a_CourseUnits-f43'
        )

        WebUI.waitForElementClickable(
            menu, TIMEOUT,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.click(menu)

        WebUI.waitForElementVisible(
            findTestObject(BASE + 'h1_CourseUnits-f43'),
            TIMEOUT,
            FailureHandling.STOP_ON_FAILURE
        )
    }

    @And("I reset all course unit filters")
    def resetCourseUnitFilters() {

        def search = findTestObject(
            BASE + 'input_SearchCourseUnits-f43'
        )

        def degreeFilter = findTestObject(
            BASE + 'select_DegreeProgrammeFilter-f43'
        )

        def allButton = findTestObject(
            BASE + 'button_AllCourseUnits-f43'
        )

        WebUI.waitForElementVisible(
            search, TIMEOUT,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.clearText(search)

        WebUI.verifyElementAttributeValue(
            search, 'value', '', TIMEOUT,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.selectOptionByLabel(
            degreeFilter,
            'All degree programmes',
            false
        )

        WebUI.verifyOptionSelectedByLabel(
            degreeFilter,
            'All degree programmes',
            false,
            TIMEOUT,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.waitForElementClickable(
            allButton, TIMEOUT,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.click(allButton)

        WebUI.verifyElementAttributeValue(
            allButton,
            'aria-pressed',
            'true',
            TIMEOUT,
            FailureHandling.STOP_ON_FAILURE
        )

        KeywordUtil.logInfo(
            'All course unit filters have been reset.'
        )
    }

    @Then("the course unit count should match the total")
    def verifyCourseUnitCount() {

        def totalObject = findTestObject(
            BASE + 'div_TotalCourseUnits-f43'
        )

        def tableObject = findTestObject(
            BASE + 'table_CourseUnits-f43'
        )

        def rowsObject = findTestObject(
            BASE + 'rows_CourseUnits-f43'
        )

        WebUI.waitForElementVisible(
            totalObject, TIMEOUT,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.waitForElementVisible(
            tableObject, TIMEOUT,
            FailureHandling.STOP_ON_FAILURE
        )

        int total = WebUI.getText(totalObject)
            .trim().toInteger()

        int actualRows = -1

        long deadline = System.currentTimeMillis() +
            TIMEOUT * 1000

        while (System.currentTimeMillis() < deadline) {

            def rows = WebUI.findWebElements(
                rowsObject, 1
            )

            actualRows = rows == null ? 0 : rows.size()

            if (actualRows == total) {
                break
            }

            Thread.sleep(250)
        }

        WebUI.verifyEqual(
            actualRows, total,
            FailureHandling.STOP_ON_FAILURE
        )

        KeywordUtil.logInfo(
            "Total course units: ${total}"
        )

        KeywordUtil.logInfo(
            "Actual table rows: ${actualRows}"
        )

        if (total == 0) {
            KeywordUtil.markFailedAndStop(
                'No course units available for FR43 validation.'
            )
        }
    }

    @And("every course unit should have an enabled view details button")
    def verifyAllViewDetailsButtons() {

        List<WebElement> rows = WebUI.findWebElements(
            findTestObject(BASE + 'rows_CourseUnits-f43'),
            TIMEOUT
        )

        List<WebElement> allButtons = WebUI.findWebElements(
            findTestObject(BASE + 'button_ViewDetails-f43'),
            TIMEOUT
        )

        WebUI.verifyEqual(
            allButtons == null ? 0 : allButtons.size(),
            rows.size(),
            FailureHandling.STOP_ON_FAILURE
        )

        rows.eachWithIndex { row, index ->

            List<WebElement> buttons = row.findElements(
                By.xpath(
                    ".//td[@data-label='Actions']" +
                    "//button[normalize-space()='View details']"
                )
            )

            WebUI.verifyEqual(
                buttons.size(), 1,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.verifyEqual(
                buttons[0].isDisplayed(), true,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.verifyEqual(
                buttons[0].isEnabled(), true,
                FailureHandling.STOP_ON_FAILURE
            )

            KeywordUtil.logInfo(
                "Row ${index + 1}: View details button is enabled."
            )
        }

        List<WebElement> codeElements = WebUI.findWebElements(
            findTestObject(BASE + 'span_CourseUnitCodes-f43'),
            TIMEOUT
        )

        courseCodes = codeElements.collect {
            it.getText().trim()
        }

        WebUI.verifyEqual(
            courseCodes.size(), rows.size(),
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.verifyEqual(
            courseCodes.every { !it.isEmpty() }, true,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.verifyEqual(
            courseCodes.toSet().size(),
            courseCodes.size(),
            FailureHandling.STOP_ON_FAILURE
        )

        KeywordUtil.logInfo(
            "Enabled View details buttons: ${rows.size()}/${rows.size()}"
        )
    }

    @And("I can view the correct details of up to four randomly selected course units")
    def verifyRandomCourseUnitDetails() {

        List<String> shuffledCodes = new ArrayList<>(
            courseCodes
        )

        Collections.shuffle(shuffledCodes)

        List<String> selectedCodes = shuffledCodes.take(
            Math.min(SAMPLE_SIZE, shuffledCodes.size())
        )

        KeywordUtil.logInfo(
            "Randomly selected course unit codes: ${selectedCodes}"
        )

        int verifiedCount = 0

        selectedCodes.each { selectedCode ->

            def detailsButton = findTestObject(
                BASE + 'button_SelectedCourseUnitDetails-f43',
                ['courseCode': selectedCode]
            )

            WebUI.waitForElementClickable(
                detailsButton, TIMEOUT,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.click(detailsButton)

            WebUI.waitForElementVisible(
                findTestObject(
                    BASE + 'h1_CourseUnitDetails-f43'
                ),
                TIMEOUT,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.waitForElementVisible(
                findTestObject(
                    BASE + 'section_CourseUnitInformation-f43'
                ),
                TIMEOUT,
                FailureHandling.STOP_ON_FAILURE
            )

            def detailsCodeObject = findTestObject(
                BASE + 'dd_CourseUnitCodeDetails-f43'
            )

            WebUI.waitForElementVisible(
                detailsCodeObject, TIMEOUT,
                FailureHandling.STOP_ON_FAILURE
            )

            String detailsCode = WebUI.getText(
                detailsCodeObject
            ).trim()

            WebUI.verifyEqual(
                detailsCode, selectedCode,
                FailureHandling.STOP_ON_FAILURE
            )

            verifiedCount++

            KeywordUtil.logInfo(
                "Table code: ${selectedCode} | " +
                "Details code: ${detailsCode} | MATCH"
            )

            def backButton = findTestObject(
                BASE + 'btn_BackToCourseUnits-f43'
            )

            WebUI.waitForElementClickable(
                backButton, TIMEOUT,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.click(backButton)

            WebUI.waitForElementVisible(
                findTestObject(BASE + 'h1_CourseUnits-f43'),
                TIMEOUT,
                FailureHandling.STOP_ON_FAILURE
            )

            resetCourseUnitFilters()

            verifyCourseUnitCount()
        }

        WebUI.verifyEqual(
            verifiedCount, selectedCodes.size(),
            FailureHandling.STOP_ON_FAILURE
        )

        KeywordUtil.logInfo(
            "Successfully verified course unit details: " +
            "${verifiedCount}/${selectedCodes.size()}"
        )
    }
}
