package operations
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import io.cucumber.java.en.And
import io.cucumber.java.en.Then
import io.cucumber.java.en.When

// FR30 - Professor's course unit details
class ProfessorCourseUnitDetails {

	private static final int TIMEOUT = 10

	@When("I open the details of the course unit {string}")
	def I_open_the_details_of_the_course_unit(String unit) {
		def link = findTestObject('Page_ATLAS/Professor/a_view_details', [('unit') : unit])
		WebUI.waitForElementClickable(link, TIMEOUT)
		WebUI.click(link)
	}

	private static information(String field) {
		return findTestObject('Page_ATLAS/Professor/strong_course_unit_information', [('field') : field])
	}

	@Then("I see {string} with the value {string} in the course unit information")
	def I_see_the_course_unit_information_value(String field, String value) {
		WebUI.waitForElementVisible(information(field), TIMEOUT)
		assert WebUI.getText(information(field)) == value
	}

	@And("I do not see the course unit information")
	def I_do_not_see_the_course_unit_information() {
		assert WebUI.waitForElementNotPresent(information('Course unit'), 2) : 'The course unit information should not be shown'
	}

	private static studentRow(String student) {
		return findTestObject('Page_ATLAS/Professor/tr_enrolled_student', [('student') : student])
	}

	@And("I see the enrolled student {string}")
	def I_see_the_enrolled_student(String student) {
		assert WebUI.waitForElementVisible(studentRow(student), TIMEOUT) : "Student '${student}' is not in the enrolled students table"
	}

	@And("I do not see the enrolled student {string}")
	def I_do_not_see_the_enrolled_student(String student) {
		assert WebUI.waitForElementNotPresent(studentRow(student), 2) : "Student '${student}' should not be in the enrolled students table"
	}
}
