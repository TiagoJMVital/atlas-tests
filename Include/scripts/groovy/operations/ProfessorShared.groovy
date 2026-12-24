package operations
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import io.cucumber.java.en.And
import io.cucumber.java.en.Then
import io.cucumber.java.en.When

// Steps shared by the professor tests (FR30, FR31, FR33, FR34, FR35)
class ProfessorShared {

	private static final int TIMEOUT = 10

	@And("I see a class of {string} on {string} at {string} in room {string}")
	def I_see_a_class(String unit, String day, String time, String room) {
		def block = findTestObject('Page_ATLAS/Professor/div_schedule_class', [('unit') : unit, ('day') : day, ('time') : time, ('room') : room])
		assert WebUI.waitForElementPresent(block, TIMEOUT) : "No class of '${unit}' on ${day} at ${time} in ${room}"
	}

	@When("I select the course unit {string}")
	def I_select_the_course_unit(String unit) {
		def select = findTestObject('Page_ATLAS/Professor/select_course_unit')
		WebUI.waitForElementVisible(select, TIMEOUT)
		WebUI.selectOptionByLabel(select, unit, false)
	}

	@And("I click on {string} of the evaluation {string}")
	def I_click_on_button_of_the_evaluation(String button, String evaluation) {
		def target = findTestObject('Page_ATLAS/Professor/button_evaluation_action', [('evaluation') : evaluation, ('button') : button])
		WebUI.waitForElementClickable(target, TIMEOUT)
		WebUI.scrollToElement(target, TIMEOUT)
		WebUI.click(target)
	}

	@Then("I see the message {string} in the evaluation {string}")
	def I_see_the_message_in_the_evaluation(String message, String evaluation) {
		assert WebUI.waitForElementVisible(findTestObject('Page_ATLAS/Professor/strong_evaluation_message', [('evaluation') : evaluation, ('message') : message]), TIMEOUT) : "Message '${message}' was not shown"
	}
}
