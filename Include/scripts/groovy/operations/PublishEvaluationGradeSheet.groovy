package operations
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import io.cucumber.java.en.And
import io.cucumber.java.en.Then
import io.cucumber.java.en.When

// FR35 - Publish evaluation grade sheet
class PublishEvaluationGradeSheet {

	private static final int TIMEOUT = 10

	@And("I can not click on {string} of the evaluation {string}")
	def I_can_not_click_on_button_of_the_evaluation(String button, String evaluation) {
		def target = findTestObject('Page_ATLAS/Professor/button_evaluation_action', [('evaluation') : evaluation, ('button') : button])
		WebUI.waitForElementVisible(target, TIMEOUT)
		assert WebUI.getAttribute(target, 'disabled') != null : "The button '${button}' should be disabled"
	}

	// The student side

	@When("I view the published grade sheet of {string}")
	def I_view_the_published_grade_sheet_of(String unit) {
		def button = findTestObject('Page_ATLAS/Professor/button_view_grade_sheet_of_unit', [('unit') : unit])
		WebUI.waitForElementClickable(button, TIMEOUT)
		WebUI.click(button)
	}

	private static publishedGrade(String evaluation, String unit) {
		return findTestObject('Page_ATLAS/Professor/td_published_grade', [('unit') : unit, ('evaluation') : evaluation])
	}

	@Then("I see the grade {string} for {string} of {string}")
	def I_see_the_published_grade(String grade, String evaluation, String unit) {
		WebUI.waitForElementVisible(publishedGrade(evaluation, unit), TIMEOUT)
		assert WebUI.getText(publishedGrade(evaluation, unit)) == grade
	}

	@Then("I do not see a grade for {string} of {string}")
	def I_do_not_see_a_grade(String evaluation, String unit) {
		assert WebUI.waitForElementNotPresent(publishedGrade(evaluation, unit), 3) : "The grade of '${evaluation}' is visible before being published"
	}
}
