
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import org.openqa.selenium.WebElement

// Create reusable dynamic test objects
TestObject enrolledCourseNames = new TestObject('EnrolledCourseNames')
enrolledCourseNames.addProperty('xpath', ConditionType.EQUALS,
    "//h2[@class='unit-card__name']")

TestObject timetableMenu = new TestObject('TimetableMenu')
timetableMenu.addProperty('xpath', ConditionType.EQUALS,
    "//a[@href='/student/timetable']")

TestObject timetableGrid = new TestObject('TimetableGrid')
timetableGrid.addProperty('xpath', ConditionType.EQUALS,
    "//div[@class='timetable']")

TestObject timetableCourseNames = new TestObject('TimetableCourseNames')
timetableCourseNames.addProperty('xpath', ConditionType.EQUALS,
    "//div[contains(@class,'timetable__block')]/strong")

TestObject weekdays = new TestObject('Weekdays')
weekdays.addProperty('css', ConditionType.EQUALS,
    'div.timetable > div.timetable__day')

// Step 1: Open browser and navigate to ATLAS
WebUI.openBrowser('')

try {

    WebUI.navigateToUrl('http://localhost:5173/login')

    // Step 2: Log in as a student
    WebUI.setText(
        findTestObject('Page_ATLAS/input_namestudent.atlas.pt'),
        'marco.costa@student.atlas.pt')

    WebUI.setEncryptedText(
        findTestObject('Page_ATLAS/input_Password _'),
        '6sM+U/Y5I78mmVEU4mthYLOjzeROEq33Ha31U7zB0Vo=')

    WebUI.click(findTestObject('Page_ATLAS/button_Sign in'))

    // Step 3: Navigate to Course units
    assert WebUI.waitForElementVisible(
        findTestObject('Page_ATLAS/span_Course units'), 30)

    assert WebUI.waitForElementClickable(
        findTestObject('Page_ATLAS/span_Course units'), 30)

    WebUI.click(findTestObject('Page_ATLAS/span_Course units'))

    // Step 4: Retrieve enrolled courses dynamically
    assert WebUI.waitForElementVisible(enrolledCourseNames, 30)

    List<WebElement> enrolledElements =
        WebUI.findWebElements(enrolledCourseNames, 30)

    Set<String> enrolledCourses = enrolledElements.collect {
        it.getText().trim()
    } as Set

    KeywordUtil.logInfo("Enrolled courses: ${enrolledCourses}")

    // Step 5: Navigate to Timetable
    assert WebUI.waitForElementClickable(timetableMenu, 30)

    WebUI.click(timetableMenu)

    // Step 6: Verify timetable page
    assert WebUI.waitForElementVisible(timetableGrid, 30)

    WebUI.verifyTextPresent('My timetable', false)

    WebUI.verifyElementVisible(timetableGrid)

    // Step 7: Verify weekday headers
    List<WebElement> dayElements =
        WebUI.findWebElements(weekdays, 30)

    List<String> actualDays = dayElements.collect {
        it.getText().trim()
    }

    List<String> expectedDays = [
        'Monday', 'Tuesday', 'Wednesday',
        'Thursday', 'Friday'
    ]

    assert actualDays == expectedDays :
        "Incorrect weekday headers: ${actualDays}"

    // Step 8: Retrieve displayed course sessions dynamically
    List<WebElement> scheduledElements =
        WebUI.findWebElements(timetableCourseNames, 30)

    assert scheduledElements != null &&
        !scheduledElements.isEmpty() :
        'No scheduled classes found for the test student'

    Set<String> scheduledCourses = scheduledElements.collect {
        it.getText().trim()
    } as Set

    KeywordUtil.logInfo("Scheduled courses: ${scheduledCourses}")

    KeywordUtil.logInfo(
        "Total scheduled sessions: ${scheduledElements.size()}")

    // Step 9: Verify that displayed courses belong to the student
    scheduledCourses.each { course ->

        assert enrolledCourses.contains(course) :
            "Unexpected course in timetable: ${course}"

        KeywordUtil.logInfo("Verified course: ${course}")
    }

    KeywordUtil.markPassed(
        'FR20: Student timetable successfully verified.')

} finally {

    // Step 10: Close browser
    WebUI.closeBrowser()
}
