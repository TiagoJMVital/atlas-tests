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

class ViewStudentEvaluationGradeSheets {

    @When("I access the academic record for grade sheets")
def accessAcademicRecord() {

    def academicRecord = findTestObject(
        'Page_ATLAS/a_AcademicRecord_f18'
    )

    WebUI.waitForElementClickable(
        academicRecord,
        10,
        FailureHandling.STOP_ON_FAILURE
    )

    WebUI.click(
        academicRecord,
        FailureHandling.STOP_ON_FAILURE
    )
}

    @Then("I can view the academic record sections")
    def verifyAcademicRecordSections() {

        def objects = [
            'Page_ATLAS/h1_AcademicRecord_f18',
            'Page_ATLAS/heading_MyCourseUnits-f18',
            'Page_ATLAS/heading_GradeSheet-f18',
            'Page_ATLAS/table_MyCourseUnits-f18'
        ]

        objects.each { objectPath ->

            WebUI.waitForElementVisible(
                findTestObject(objectPath),
                10,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.verifyElementVisible(
                findTestObject(objectPath),
                FailureHandling.STOP_ON_FAILURE
            )
        }
    }

    @And("I can view the evaluation grade sheet for each course with a View button")
    def verifyEvaluationGradeSheets() {

        def coursesTableObject = findTestObject(
            'Page_ATLAS/table_MyCourseUnits-f18'
        )

        WebElement coursesTable = WebUI.findWebElement(
            coursesTableObject, 10
        )

        By viewLocator = By.xpath(
            ".//button[contains(@class,'link-button')]"
        )

        List<WebElement> buttons = coursesTable
            .findElements(viewLocator)
            .findAll { it.isDisplayed() && it.isEnabled() }

        int totalButtons = buttons.size()

        KeywordUtil.logInfo(
            "Available View buttons: " + totalButtons
        )

        if (totalButtons == 0) {

            KeywordUtil.logInfo(
                "No published grade sheets available. Valid state."
            )

            return
        }

        for (int i = 0; i < totalButtons; i++) {

            coursesTable = WebUI.findWebElement(
                coursesTableObject, 10
            )

            buttons = coursesTable
                .findElements(viewLocator)
                .findAll { it.isDisplayed() && it.isEnabled() }

            WebElement button = buttons.get(i)

            WebElement row = button.findElement(
                By.xpath('./ancestor::tr[1]')
            )

            String courseName = row.findElement(
                By.xpath('./td[1]')
            ).getText().trim().replaceAll(/\s+/, ' ')

            button.click()

            def sheetObject = findTestObject(
                'Page_ATLAS/table_GradeSheet-f18'
            )

            WebUI.waitForElementVisible(
                sheetObject,
                10,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.verifyElementVisible(
                sheetObject,
                FailureHandling.STOP_ON_FAILURE
            )

            String expectedCaption =
                "Published grades of " + courseName

            WebElement table = null
            boolean correctCourse = false

            for (int attempt = 0; attempt < 10; attempt++) {

                table = WebUI.findWebElement(sheetObject, 10)

                String actualCaption = table
                    .findElement(By.tagName('caption'))
                    .getAttribute('textContent')
                    .trim().replaceAll(/\s+/, ' ')

                if (actualCaption == expectedCaption) {
                    correctCourse = true
                    break
                }

                WebUI.delay(1)
            }

            WebUI.verifyEqual(
                correctCourse,
                true,
                FailureHandling.STOP_ON_FAILURE
            )

            List<String> headers = table.findElements(
                By.xpath('./thead/tr/th')
            ).collect {
                it.getText().trim()
            }

            ['Evaluation', 'Grade', 'Result'].each { header ->

                WebUI.verifyEqual(
                    headers.contains(header),
                    true,
                    FailureHandling.STOP_ON_FAILURE
                )
            }

            List<WebElement> evaluationRows =
                table.findElements(By.xpath('./tbody/tr'))

            WebUI.verifyEqual(
                evaluationRows.size() > 0,
                true,
                FailureHandling.STOP_ON_FAILURE
            )

            evaluationRows.each { evaluationRow ->

                List<WebElement> cells =
                    evaluationRow.findElements(By.tagName('td'))

                WebUI.verifyEqual(
                    cells.size() >= 3,
                    true,
                    FailureHandling.STOP_ON_FAILURE
                )

                cells.take(3).each { cell ->

                    WebUI.verifyEqual(
                        cell.isDisplayed() &&
                        !cell.getText().trim().isEmpty(),
                        true,
                        FailureHandling.STOP_ON_FAILURE
                    )
                }
            }

            KeywordUtil.logInfo(
                "Grade sheet validated for: " + courseName
            )
        }
    }
}