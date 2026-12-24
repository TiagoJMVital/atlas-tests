package operations
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import io.cucumber.java.en.And
import io.cucumber.java.en.Then

// FR29 - View course units
class ProfessorCourseUnits {

	private static final int TIMEOUT = 10

	@Then("I see {int} assigned course units")
	def I_see_assigned_course_units(Integer total) {
		def heading = findTestObject('Page_ATLAS/Professor/h2_assigned_course_units')
		WebUI.waitForElementVisible(heading, TIMEOUT)
		assert WebUI.getText(heading) == "Assigned course units (${total})".toString()
	}

	@And("I see the course unit {string} in the list")
	def I_see_the_course_unit_in_the_list(String unit) {
		assert WebUI.waitForElementVisible(findTestObject('Page_ATLAS/Professor/card_course_unit', [('unit') : unit]), TIMEOUT) : "Course unit '${unit}' is not in the list"
	}

	@And("I do not see the course unit {string} in the list")
	def I_do_not_see_the_course_unit_in_the_list(String unit) {
		assert WebUI.waitForElementNotPresent(findTestObject('Page_ATLAS/Professor/card_course_unit', [('unit') : unit]), 2) : "Course unit '${unit}' should not be in the list"
	}
}
