package operations
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import io.cucumber.java.en.And
import io.cucumber.java.en.Then
import io.cucumber.java.en.When

// Steps shared by the professor tests (FR30, FR31, FR33, FR34, FR35)
class ProfessorShared {

	private static final int TIMEOUT = 10

	// FR30 and FR31

	@And("I see a class of {string} on {string} at {string} in room {string}")
	def I_see_a_class(String unit, String day, String time, String room) {
		def block = findTestObject('Page_ATLAS/Professor/div_schedule_class', [('unit') : unit, ('day') : day, ('time') : time, ('room') : room])
		assert WebUI.waitForElementPresent(block, TIMEOUT) : "No class of '${unit}' on ${day} at ${time} in ${room}"
	}

	// FR33, FR34 and FR35

	private static void openEvaluationSection(String button, String evaluation, String unit) {
		def menu = findTestObject('Page_ATLAS/Professor/a_menu_item', [('label') : 'Evaluations & grades'])
		WebUI.waitForElementClickable(menu, TIMEOUT)
		WebUI.click(menu)

		def select = findTestObject('Page_ATLAS/Professor/select_course_unit')
		WebUI.waitForElementVisible(select, TIMEOUT)
		WebUI.selectOptionByLabel(select, unit, false)
		waitForLoading()

		clickOnEvaluationButton(button, evaluation)
		waitForLoading()
	}

	// The lists are empty for a moment before they load
	private static void waitForLoading() {
		WebUI.delay(1)
		assert WebUI.waitForElementNotPresent(findTestObject('Page_ATLAS/Professor/p_loading'), TIMEOUT) : 'The page did not finish loading'
	}

	private static evaluationButton(String button, String evaluation) {
		return findTestObject('Page_ATLAS/Professor/button_evaluation_action', [('evaluation') : evaluation, ('button') : button])
	}

	private static void clickOnEvaluationButton(String button, String evaluation) {
		def target = evaluationButton(button, evaluation)
		WebUI.waitForElementClickable(target, TIMEOUT)
		WebUI.scrollToElement(target, TIMEOUT)
		WebUI.click(target)
	}

	private static gradeInput(String evaluation, String student) {
		return findTestObject('Page_ATLAS/Professor/input_grade', [('evaluation') : evaluation, ('student') : student])
	}

	@When("I open the submissions of {string} in {string}")
	def I_open_the_submissions(String evaluation, String unit) {
		openEvaluationSection('View submissions', evaluation, unit)
	}

	@When("I open the grade sheet of {string} in {string}")
	def I_open_the_grade_sheet(String evaluation, String unit) {
		openEvaluationSection('View grade sheet', evaluation, unit)
	}

	@And("I click on {string} of the evaluation {string}")
	def I_click_on_button_of_the_evaluation(String button, String evaluation) {
		clickOnEvaluationButton(button, evaluation)
	}

	@And("I do not see the button {string} in the evaluation {string}")
	def I_do_not_see_the_button(String button, String evaluation) {
		assert WebUI.waitForElementNotPresent(evaluationButton(button, evaluation), 2) : "The button '${button}' should not be available"
	}

	@Then("I see the message {string} in the evaluation {string}")
	def I_see_the_message_in_the_evaluation(String message, String evaluation) {
		assert WebUI.waitForElementVisible(findTestObject('Page_ATLAS/Professor/text_evaluation_message', [('evaluation') : evaluation, ('message') : message]), TIMEOUT) : "Message '${message}' was not shown"
	}

	// FR34 and FR35

	@When("I enter the grade {string} for {string} in {string}")
	def I_enter_the_grade(String grade, String student, String evaluation) {
		def input = gradeInput(evaluation, student)
		WebUI.waitForElementVisible(input, TIMEOUT)
		WebUI.setText(input, grade)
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
		assert WebUI.getAttribute(input, 'disabled') != null : 'The grade can still be edited'
	}
}
