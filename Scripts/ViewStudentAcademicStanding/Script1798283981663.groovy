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

TestObject academicKPIs = new TestObject('AcademicKPIs')
academicKPIs.addProperty('css', ConditionType.EQUALS,
    'div.kpis > div.kpi')

TestObject courseTable = new TestObject('CourseTable')
courseTable.addProperty('css', ConditionType.EQUALS,
    'div[aria-label="My course units"] table')

TestObject courseHeaders = new TestObject('CourseHeaders')
courseHeaders.addProperty('css', ConditionType.EQUALS,
    'div[aria-label="My course units"] table thead th')

TestObject courseRows = new TestObject('CourseRows')
courseRows.addProperty('css', ConditionType.EQUALS,
    'div[aria-label="My course units"] table tbody tr')

WebUI.openBrowser('')

try {

    // Step 1: Navigate to the login page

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

    // Step 5: Verify the Academic record page

    assert WebUI.waitForElementVisible(academicKPIs, 30)

    WebUI.verifyTextPresent('Academic record', false)

    // Step 6: Retrieve academic standing indicators

    List<WebElement> kpiElements =
        WebUI.findWebElements(academicKPIs, 30)

    assert kpiElements != null && !kpiElements.isEmpty() :
        'Academic standing indicators are missing.'

    Map<String, String> academicStanding = [:]

    kpiElements.each { WebElement kpi ->

        String label = kpi.findElement(
            By.cssSelector('.kpi__label')
        ).getText().trim()

        String value = kpi.findElement(
            By.cssSelector('.kpi__value')
        ).getText().trim()

        assert !label.isEmpty() :
            'Academic indicator label is missing.'

        assert !value.isEmpty() :
            "Academic indicator value is missing: ${label}"

        academicStanding[label] = value

        KeywordUtil.logInfo("${label}: ${value}")
    }

    // Step 7: Verify required academic indicators

    List<String> expectedIndicators = [
        'Current year',
        'Current average',
        'ECTS completed'
    ]

    expectedIndicators.each { String indicator ->

        assert academicStanding.containsKey(indicator) :
            "Missing academic indicator: ${indicator}"
    }

    // Step 8: Verify the academic course table

    assert WebUI.waitForElementVisible(courseTable, 30)

    WebUI.verifyElementVisible(courseTable)

    WebUI.verifyTextPresent('My course units', false)

    // Step 9: Verify table headers

    List<WebElement> headerElements =
        WebUI.findWebElements(courseHeaders, 30)

    List<String> actualHeaders =
        headerElements.collect { it.getText().trim() }

    List<String> expectedHeaders = [
        'Course unit',
        'Year',
        'ECTS',
        'Grade',
        'Status',
        'Grade sheet'
    ]

    assert actualHeaders == expectedHeaders :
        "Unexpected table headers: ${actualHeaders}"

    KeywordUtil.logInfo(
        "Verified table headers: ${actualHeaders}"
    )

    // Step 10: Retrieve academic course records dynamically

    List<WebElement> rows =
        WebUI.findWebElements(courseRows, 30)

    assert rows != null && !rows.isEmpty() :
        'No academic course records found for the test student.'

    KeywordUtil.logInfo(
        "Total academic course records: ${rows.size()}"
    )

    // Step 11: Verify information for each course record

    rows.eachWithIndex { WebElement row, int index ->

        List<WebElement> cells =
            row.findElements(By.tagName('td'))

        assert cells.size() == expectedHeaders.size() :
            "Invalid table structure in row ${index + 1}"

        List<String> courseInformation =
            cells.collect { it.getText().trim() }

        expectedHeaders.eachWithIndex { String header, int column ->

            assert !courseInformation[column].isEmpty() :
                "Missing ${header} in row ${index + 1}"
        }

        KeywordUtil.logInfo(
            "Course record ${index + 1}: ${courseInformation}"
        )
    }

    // Step 12: Mark the test as passed

    KeywordUtil.markPassed(
        'FR17: Student academic standing successfully verified.'
    )

} finally {

    // Step 13: Close the browser

    WebUI.closeBrowser()
}