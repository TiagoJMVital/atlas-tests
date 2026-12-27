package operations
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import io.cucumber.java.en.And
import io.cucumber.java.en.Then
import io.cucumber.java.en.When

import org.openqa.selenium.Keys

// FR34 - Fill evaluation grade sheet
class FillEvaluationGradeSheet {

	private static final int TIMEOUT = 10

	private static gradeInput(String evaluation, String student) {
		return findTestObject('Page_ATLAS/Professor/input_grade', [('evaluation') : evaluation, ('student') : student])
	}

	@And("I see {string} in the grade sheet of {string}")
	def I_see_the_student_in_the_grade_sheet(String student, String evaluation) {
		assert WebUI.waitForElementVisible(gradeInput(evaluation, student), TIMEOUT) : "Student '${student}' is not in the grade sheet"
	}

	@When("I clear the grade of {string} in {string}")
	def I_clear_the_grade(String student, String evaluation) {
		def input = gradeInput(evaluation, student)
		WebUI.waitForElementVisible(input, TIMEOUT)
		WebUI.sendKeys(input, Keys.chord(Keys.CONTROL, 'a') + Keys.BACK_SPACE)
	}

	@And("I see the grade error {string} for {string} in {string}")
	def I_see_the_grade_error(String message, String student, String evaluation) {
		def error = findTestObject('Page_ATLAS/Professor/span_grade_error', [('evaluation') : evaluation, ('student') : student])
		WebUI.waitForElementVisible(error, TIMEOUT)
		assert WebUI.getText(error) == message
	}

	@Then("the grade of {string} in {string} is {string}")
	def the_grade_is(String student, String evaluation, String grade) {
		def input = gradeInput(evaluation, student)
		WebUI.waitForElementVisible(input, TIMEOUT)
		assert new BigDecimal(WebUI.getAttribute(input, 'value')) == new BigDecimal(grade)
	}

	@Then("the grade of {string} in {string} is empty")
	def the_grade_is_empty(String student, String evaluation) {
		def input = gradeInput(evaluation, student)
		WebUI.waitForElementVisible(input, TIMEOUT)
		assert WebUI.getAttribute(input, 'value') == ''
	}
}
