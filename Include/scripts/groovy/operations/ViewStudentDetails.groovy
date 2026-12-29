
package operations

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.model.FailureHandling

import org.openqa.selenium.WebElement
import org.openqa.selenium.By

import io.cucumber.java.en.When
import io.cucumber.java.en.Then

class ViewStudentDetails {

    int dashboardCount = 0

    List<String> studentNumbers = []
    List<String> selectedStudents = []

    Map<String, String> actualStudentNumbers = [:]

    String basePath = 'Page_ATLAS/'

    @When("I navigate to the administrator dashboard")
    def navigateToDashboard() {

        WebUI.click(findTestObject(
            basePath + 'a_Dashboard-f38'
        ))

        WebUI.waitForElementVisible(findTestObject(
            basePath + 'div_StudentsCount-f38'
        ), 15, FailureHandling.STOP_ON_FAILURE)
    }

    @When("I record the total number of registered students")
    def recordStudentCount() {

        String countText = WebUI.getText(findTestObject(
            basePath + 'div_StudentsCount-f38'
        )).trim()

        dashboardCount = Integer.parseInt(countText)

        KeywordUtil.logInfo(
            "Dashboard student count: " + dashboardCount
        )
    }

    @When("I navigate to the students and applicants page")
    def navigateToStudents() {

        WebUI.click(findTestObject(
            basePath + 'a_StudentsApplicants-f38'
        ))

        WebUI.waitForElementVisible(findTestObject(
            basePath + 'h3_Students-f38'
        ), 15, FailureHandling.STOP_ON_FAILURE)

        WebUI.waitForElementVisible(findTestObject(
            basePath + 'table_Students-f38'
        ), 15, FailureHandling.STOP_ON_FAILURE)
    }

    @Then("the number of student records should match the dashboard count")
    def verifyStudentCount() {

        List<WebElement> rows = WebUI.findWebElements(
            findTestObject(basePath + 'rows_Students-f38'),
            15
        )

        int tableCount = rows == null ? 0 : rows.size()

        KeywordUtil.logInfo(
            "Student table count: " + tableCount
        )

        WebUI.verifyEqual(
            tableCount,
            dashboardCount,
            FailureHandling.STOP_ON_FAILURE
        )
    }

    @Then("every student record should have an enabled View details button")
    def verifyAllViewDetailsButtons() {

        List<WebElement> rows = WebUI.findWebElements(
            findTestObject(basePath + 'rows_Students-f38'),
            15
        )

        if (rows == null || rows.isEmpty()) {
            KeywordUtil.markFailedAndStop(
                "No students available to validate FR38."
            )
        }

        studentNumbers.clear()

        rows.each { WebElement row ->

            String studentNumber = row.findElement(
                By.xpath(".//td[@data-label='Student number']")
            ).getText().trim()

            List<WebElement> buttons = row.findElements(
                By.xpath(".//button[normalize-space()='View details']")
            )

            WebUI.verifyEqual(
                buttons.size(),
                1,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.verifyEqual(
                buttons[0].isDisplayed(),
                true,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.verifyEqual(
                buttons[0].isEnabled(),
                true,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.verifyEqual(
                studentNumber.isEmpty(),
                false,
                FailureHandling.STOP_ON_FAILURE
            )

            studentNumbers.add(studentNumber)

            KeywordUtil.logInfo(
                "Enabled View details button verified for: " +
                studentNumber
            )
        }

        WebUI.verifyEqual(
            studentNumbers.unique(false).size(),
            studentNumbers.size(),
            FailureHandling.STOP_ON_FAILURE
        )
    }

    @When("I randomly select up to four distinct students")
    def selectRandomStudents() {

        List<String> shuffledStudents =
            new ArrayList<String>(studentNumbers)

        Collections.shuffle(shuffledStudents)

        int sampleSize = Math.min(
            4,
            shuffledStudents.size()
        )

        selectedStudents = shuffledStudents.take(sampleSize)

        KeywordUtil.logInfo(
            "Randomly selected students: " + selectedStudents
        )
    }

    @Then("I should be able to view the details of each selected student")
    def viewSelectedStudentDetails() {

        actualStudentNumbers.clear()

        selectedStudents.each { String studentNumber ->

            def detailsButton = findTestObject(
                basePath + 'button_SelectedStudentDetails-f38',
                [('studentNumber'): studentNumber]
            )

            WebUI.waitForElementClickable(
                detailsButton,
                15,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.click(detailsButton)

            WebUI.waitForElementVisible(findTestObject(
                basePath + 'h1_StudentDetails-f38'
            ), 15, FailureHandling.STOP_ON_FAILURE)

            WebUI.verifyElementVisible(findTestObject(
                basePath + 'h1_StudentDetails-f38'
            ), FailureHandling.STOP_ON_FAILURE)

            WebUI.waitForElementVisible(findTestObject(
                basePath + 'section_PersonalInformation-f38'
            ), 15, FailureHandling.STOP_ON_FAILURE)

            String detailsText = WebUI.getText(findTestObject(
                basePath + 'p_StudentNumberDetails-f38'
            )).trim()

            String actualStudentNumber = detailsText
                .replaceFirst(/^Student\s*·\s*/, '')
                .trim()

            actualStudentNumbers[studentNumber] =
                actualStudentNumber

            KeywordUtil.logInfo(
                "Expected student number: " + studentNumber +
                " | Actual student number: " + actualStudentNumber
            )

            WebUI.click(findTestObject(
                basePath + 'btn_BackToStudents-f38'
            ))

            WebUI.waitForElementVisible(findTestObject(
                basePath + 'table_Students-f38'
            ), 15, FailureHandling.STOP_ON_FAILURE)
        }
    }

    @Then("the student number in each personal information section should match the selected student record")
    def verifyStudentNumbers() {

        WebUI.verifyEqual(
            actualStudentNumbers.size(),
            selectedStudents.size(),
            FailureHandling.STOP_ON_FAILURE
        )

        selectedStudents.each { String expectedNumber ->

            WebUI.verifyEqual(
                actualStudentNumbers[expectedNumber],
                expectedNumber,
                FailureHandling.STOP_ON_FAILURE
            )

            KeywordUtil.logInfo(
                "Student number successfully matched: " +
                expectedNumber
            )
        }

        KeywordUtil.logInfo(
            "FR38 completed successfully. " +
            "Total students: " + dashboardCount +
            " | Randomly verified students: " +
            selectedStudents.size()
        )
    }
}
