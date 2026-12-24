package operations
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import io.cucumber.java.en.And
import io.cucumber.java.en.Then

// FR31 - Professor's schedule
class ProfessorSchedule {

	private static final int TIMEOUT = 10

	@Then("I see the page {string}")
	def I_see_the_page(String title) {
		assert WebUI.waitForElementVisible(findTestObject('Page_ATLAS/Professor/h1_page_title', [('title') : title]), TIMEOUT) : "Page '${title}' did not open"
	}

	@And("I do not see a class of {string} on {string} at {string} in room {string}")
	def I_do_not_see_a_class(String unit, String day, String time, String room) {
		def block = findTestObject('Page_ATLAS/Professor/div_schedule_class', [('unit') : unit, ('day') : day, ('time') : time, ('room') : room])
		assert WebUI.waitForElementNotPresent(block, 2) : "Unexpected class of '${unit}' on ${day} at ${time}"
	}
}
