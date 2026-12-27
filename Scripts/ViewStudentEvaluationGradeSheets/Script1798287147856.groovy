import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import org.openqa.selenium.WebElement
import org.openqa.selenium.By

// Create reusable dynamic test objects

TestObject academicRecordMenu = new TestObject('AcademicRecordMenu')
academicRecordMenu.addProperty('css', ConditionType.EQUALS,
    'a[href="/student/academic-record"]')

TestObject courseTable = new TestObject('CourseTable')
courseTable.addProperty('css', ConditionType.EQUALS,
    'div[aria-label="My course units"] table')

TestObject courseRows = new TestObject('CourseRows')
courseRows.addProperty('css', ConditionType.EQUALS,
    'div[aria-label="My course units"] table tbody tr')

TestObject gradeSheet = new TestObject('GradeSheet')
gradeSheet.addProperty('css', ConditionType.EQUALS,
    'section[aria-labelledby="sheet-title"]')

TestObject gradeSheetTable = new TestObject('GradeSheetTable')
gradeSheetTable.addProperty('css', ConditionType.EQUALS,
    'section[aria-labelledby="sheet-title"] table')

TestObject gradeSheetHeaders = new TestObject('GradeSheetHeaders')
gradeSheetHeaders.addProperty('css', ConditionType.EQUALS,
    'section[aria-labelledby="sheet-title"] table thead th')

TestObject gradeSheetRows = new TestObject('GradeSheetRows')
gradeSheetRows.addProperty('css', ConditionType.EQUALS,
    'section[aria-labelledby="sheet-title"] table tbody tr')

// Initialize counters

int verifiedSheets = 0
int skippedCourses = 0

WebUI.openBrowser('')

try {

    // Step 1: Navigate to login page

    WebUI.maximizeWindow()

    WebUI.navigateToUrl('http://localhost:5173/login')

    // Step 2: Enter student credentials

    WebUI.setText(
        findTestObject('Page_ATLAS/input_namestudent.atlas.pt'),
        'marco.costa@student.atlas.pt'
    )

WebUI.setEncryptedText(findTestObject('Page_ATLAS/input_Password _'), '6sM+U/Y5I78mmVEU4mthYLOjzeROEq33Ha31U7zB0Vo=')


    // Step 3: Sign in

    WebUI.click(
        findTestObject('Page_ATLAS/button_Sign in')
    )

    // Step 4: Navigate to Academic record

    assert WebUI.waitForElementVisible(
        academicRecordMenu, 30
    )

    assert WebUI.waitForElementClickable(
        academicRecordMenu, 30
    )

    WebUI.click(academicRecordMenu)

    assert WebUI.waitForElementVisible(courseTable, 30)

    WebUI.verifyTextPresent('Academic record', false)

    WebUI.verifyTextPresent('My course units', false)

    // Step 5: Identify course rows dynamically

    List<WebElement> rows = WebUI.findWebElements(
        courseRows, 30
    )

    assert rows != null && !rows.isEmpty() :
        'No course records found for the test student.'

    int totalCourses = rows.size()

    KeywordUtil.logInfo(
        "Total course units: ${totalCourses}"
    )

    // Step 6: Iterate through all course units

    for (int i = 0; i < totalCourses; i++) {

        // Refresh elements to avoid stale references

        rows = WebUI.findWebElements(courseRows, 30)

        WebElement row = rows.get(i)

        List<WebElement> cells = row.findElements(
            By.tagName('td')
        )

        assert cells.size() == 6 :
            "Unexpected table structure in row ${i + 1}"

        String courseName = cells.get(0).getText().trim()

        assert !courseName.isEmpty() :
            "Missing course name in row ${i + 1}"

        // Locate View button in Grade sheet column

        List<WebElement> viewButtons = cells.get(5)
            .findElements(By.cssSelector('button.link-button'))
            .findAll { it.getText().trim() == 'View' }

        // Skip courses without an available grade sheet

        if (viewButtons.isEmpty()) {

            skippedCourses++

            KeywordUtil.logInfo(
                "SKIPPED: ${courseName} - No View button available."
            )

            continue
        }

        assert viewButtons.size() == 1 :
            "Unexpected number of View buttons for ${courseName}"

        // Step 7: Open the available grade sheet

        TestObject viewButton = new TestObject(
            "ViewButton_${i}"
        )

        viewButton.addProperty(
            'css',
            ConditionType.EQUALS,
            "div[aria-label='My course units'] table tbody tr:nth-child(${i + 1}) td:nth-child(6) button.link-button"
        )

        assert WebUI.waitForElementClickable(
            viewButton, 30
        )

        WebUI.click(viewButton)

        // Step 8: Verify selected course

        assert WebUI.waitForElementAttributeValue(
            viewButton,
            'aria-pressed',
            'true',
            30
        ) : "Course selection failed for ${courseName}"

        assert WebUI.waitForElementVisible(
            gradeSheet, 30
        )

        // Verify that the displayed grade sheet
        // belongs to the selected course

        TestObject selectedGradeTable = new TestObject(
            "SelectedGradeTable_${i}"
        )

        selectedGradeTable.addProperty(
            'xpath',
            ConditionType.EQUALS,
            "//section[@aria-labelledby='sheet-title']//div[@aria-label=concat('Published grades of ', //div[@aria-label='My course units']//tbody/tr[${i + 1}]/td[1]/span)]/table"
        )

        assert WebUI.waitForElementVisible(
            selectedGradeTable, 30
        ) : "Grade sheet did not update for ${courseName}"

        WebElement sheet = WebUI.findWebElement(
            gradeSheet, 30
        )

        String displayedCourse = sheet.findElement(
            By.cssSelector('div > p.list-card__subtitle')
        ).getText().trim()

        assert displayedCourse == courseName :
            "Expected ${courseName}, but displayed ${displayedCourse}"

        // Step 9: Verify grade sheet table

        assert WebUI.waitForElementVisible(
            gradeSheetTable, 30
        )

        List<WebElement> headers = WebUI.findWebElements(
            gradeSheetHeaders, 30
        )

        List<String> actualHeaders = headers.collect {
            it.getText().trim()
        }

        List<String> expectedHeaders = [
            'Evaluation',
            'Grade',
            'Result'
        ]

        assert actualHeaders == expectedHeaders :
            "Unexpected grade sheet headers: ${actualHeaders}"

        // Step 10: Validate evaluation records

        List<WebElement> evaluations = WebUI.findWebElements(
            gradeSheetRows, 30
        )

        assert evaluations != null && !evaluations.isEmpty() :
            "No evaluation records found for ${courseName}"

        evaluations.eachWithIndex {
            WebElement evaluation, int index ->

            List<WebElement> evaluationCells =
                evaluation.findElements(By.tagName('td'))

            assert evaluationCells.size() == 3 :
                "Invalid evaluation row structure."

            String evaluationName =
                evaluationCells.get(0).getText().trim()

            String grade =
                evaluationCells.get(1).getText().trim()

            String result =
                evaluationCells.get(2).getText().trim()

            assert !evaluationName.isEmpty() :
                "Missing evaluation information."

            assert !grade.isEmpty() :
                "Missing grade information."

            assert !result.isEmpty() :
                "Missing evaluation result."

            KeywordUtil.logInfo(
                "Course: ${courseName} | " +
                "Evaluation: ${evaluationName} | " +
                "Grade: ${grade} | Result: ${result}"
            )
        }

        verifiedSheets++

        KeywordUtil.logInfo(
            "VERIFIED: ${courseName}"
        )
    }

    // Step 11: Report execution summary

    KeywordUtil.logInfo('========== FR18 SUMMARY ==========')

    KeywordUtil.logInfo(
        "Total course units: ${totalCourses}"
    )

    KeywordUtil.logInfo(
        "Verified grade sheets: ${verifiedSheets}"
    )

    KeywordUtil.logInfo(
        "Courses without View button: ${skippedCourses}"
    )

    assert verifiedSheets + skippedCourses == totalCourses :
        'Not all course units were processed.'

    if (verifiedSheets > 0) {

        KeywordUtil.markPassed(
            "FR18: All ${verifiedSheets} available grade sheets successfully verified."
        )

    } else {

        KeywordUtil.markWarning(
            'FR18: No View buttons available. Positive grade sheet validation was not executed.'
        )
    }

} finally {

    // Step 12: Close browser

    WebUI.closeBrowser()
}