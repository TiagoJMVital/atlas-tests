package operations
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import io.cucumber.java.en.And
import io.cucumber.java.en.Then
import io.cucumber.java.en.When

// FR35 - Publish evaluation grade sheet
class PublishEvaluationGradeSheet {

	private static final int TIMEOUT = 10

	private static gradeInput(String evaluation, String student) {
		return findTestObject('Page_ATLAS/Professor/input_grade', [('evaluation') : evaluation, ('student') : student])
	}

	@Then("the grade sheet of {string} has the status {string}")
	def the_grade_sheet_has_the_status(String evaluation, String status) {
		def chip = findTestObject('Page_ATLAS/Professor/span_grade_sheet_status', [('evaluation') : evaluation])
		WebUI.waitForElementVisible(chip, TIMEOUT)
		// getText returns the text as displayed, which CSS may turn into capitals
		assert WebUI.getText(chip).equalsIgnoreCase(status)
	}

	@And("I can not edit the grade of {string} in {string}")
	def I_can_not_edit_the_grade(String student, String evaluation) {
		def input = gradeInput(evaluation, student)
		WebUI.waitForElementVisible(input, TIMEOUT)
		assert WebUI.getAttribute(input, 'disabled') != null : 'The grade can still be edited after publishing'
	}

	@When("I view the published grade sheet of {string}")
	def I_view_the_published_grade_sheet_of(String unit) {
		def button = findTestObject('Page_ATLAS/Professor/button_view_grade_sheet_of_unit', [('unit') : unit])
		WebUI.waitForElementClickable(button, TIMEOUT)
		WebUI.click(button)
	}

	@Then("I see the grade {string} for {string} of {string}")
	def I_see_the_published_grade(String grade, String evaluation, String unit) {
		def cell = findTestObject('Page_ATLAS/Professor/td_published_grade', [('unit') : unit, ('evaluation') : evaluation])
		WebUI.waitForElementVisible(cell, TIMEOUT)
		assert WebUI.getText(cell) == grade
	}

	@Then("I do not see a grade for {string} of {string}")
	def I_do_not_see_a_grade(String evaluation, String unit) {
		def cell = findTestObject('Page_ATLAS/Professor/td_published_grade', [('unit') : unit, ('evaluation') : evaluation])
		assert WebUI.waitForElementNotPresent(cell, 3) : "The grade of '${evaluation}' is visible before being published"
	}
}
