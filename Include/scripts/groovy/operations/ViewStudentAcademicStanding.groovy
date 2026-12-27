
package operations

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling

import io.cucumber.java.en.When
import io.cucumber.java.en.Then

class ViewStudentAcademicStanding {

    @When("I navigate to my academic record")
    def I_navigate_to_my_academic_record() {

        WebUI.waitForElementClickable(
            findTestObject('Page_ATLAS/a_AcademicRecord'),
            10,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.click(
            findTestObject('Page_ATLAS/a_AcademicRecord')
        )
    }

    @Then("I can view my academic standing information")
    def I_can_view_my_academic_standing_information() {

        WebUI.waitForElementVisible(
            findTestObject('Page_ATLAS/h1_AcademicRecord'),
            10,
            FailureHandling.STOP_ON_FAILURE
        )

        WebUI.verifyElementVisible(
            findTestObject('Page_ATLAS/h1_AcademicRecord'),
            FailureHandling.STOP_ON_FAILURE
        )
    }
}
