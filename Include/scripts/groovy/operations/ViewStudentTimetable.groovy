package operations

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling

import io.cucumber.java.en.When
import io.cucumber.java.en.Then

class ViewStudentTimetable {

    @When("I navigate to my timetable")
    def navigateToTimetable() {

        def timetableLink = findTestObject(
            'Page_ATLAS/a_Timetable-f20'
        )

        WebUI.waitForElementClickable(
            timetableLink,
            10,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.click(
            timetableLink,
            FailureHandling.STOP_ON_FAILURE
        )
    }

    @Then("I can view my timetable")
    def verifyTimetable() {

        def objects = [
            'Page_ATLAS/h1_MyTimetable-f20',
            'Page_ATLAS/div_Timetable-f20'
        ]

        objects.each { objectPath ->

            def testObject = findTestObject(objectPath)

            WebUI.waitForElementVisible(
                testObject,
                10,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.verifyElementVisible(
                testObject,
                FailureHandling.STOP_ON_FAILURE
            )
        }
    }
}