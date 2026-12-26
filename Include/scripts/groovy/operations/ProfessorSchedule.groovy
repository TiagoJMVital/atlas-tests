package operations
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import common.Portal

import io.cucumber.java.en.And
import io.cucumber.java.en.Then

// FR31 - Professor's schedule
class ProfessorSchedule {

	private static final int TIMEOUT = 10

	@Then("I see the page {string}")
	def I_see_the_page(String title) {
		assert WebUI.waitForElementVisible(findTestObject('Page_ATLAS/Professor/h1_page_title', [('title') : title]), TIMEOUT) : "Page '${title}' did not open"
	}

	@And("I do not see any class of {string}")
	def I_do_not_see_any_class_of(String unit) {
		assert WebUI.waitForElementNotPresent(findTestObject('Page_ATLAS/Professor/div_schedule_class_of_unit', [('unit') : unit]), 2) : "Unexpected class of '${unit}'"
	}

	// Degree programme and curricular year where the timetable of a course unit is created
	private static final Map<String, List<String>> DEGREES = [
		'Introduction to Programming' : ['BSc in Informatics Engineering', 'Year 1']
	]

	private static final String NEW_SHIFT = 'TP9'

	private static void select(String field, String label, boolean isRegex) {
		def list = findTestObject('Page_ATLAS/Professor/select_admin_timetable', [('field') : field])
		WebUI.waitForElementClickable(list, TIMEOUT)
		WebUI.selectOptionByLabel(list, label, isRegex)
	}

	private static void fill(String field, String value) {
		WebUI.setText(findTestObject('Page_ATLAS/Professor/input_admin_timetable', [('field') : field]), value)
	}

	@And("I create a class of {string} on {string} at {string} in room {string}")
	def I_create_a_class(String unit, String day, String time, String room) {
		Portal portal = new Portal()
		portal.I_open_the_menu('Timetables')

		select('degree', DEGREES[unit][0], false)
		select('year', DEGREES[unit][1], false)
		select('course-unit', "${unit} .*".toString(), true)
		assert WebUI.waitForElementVisible(findTestObject('Page_ATLAS/Professor/div_admin_timetable_grid'), TIMEOUT) : 'The timetable did not load'

		// The class stays in the database, so a second run uses the same one
		def existing = findTestObject('Page_ATLAS/Professor/tr_admin_class_shift', [('unit') : unit, ('shift') : NEW_SHIFT])
		if (WebUI.waitForElementPresent(existing, 2)) {
			KeywordUtil.logInfo("The class ${NEW_SHIFT} of ${unit} already exists")
			return
		}

		fill('shift-name', NEW_SHIFT)
		select('shift-type', 'TP', false)
		fill('capacity', '20')
		fill('room', room)

		def slot = findTestObject('Page_ATLAS/Professor/button_admin_timetable_slot', [('day') : day, ('time') : time])
		WebUI.scrollToElement(slot, TIMEOUT)
		WebUI.click(slot)

		def save = findTestObject('Page_ATLAS/Professor/button_by_label', [('label') : 'Save timetable'])
		WebUI.scrollToElement(save, TIMEOUT)
		WebUI.click(save)
		portal.I_see_the_message('Schedule saved successfully')
	}

	private static classOf(String unit, String day, String time) {
		return findTestObject('Page_ATLAS/Professor/div_schedule_class', [('unit') : unit, ('day') : day, ('time') : time, ('room') : ''])
	}

	@And("the classes of {string} and {string} on {string} at {string} are side by side")
	def the_classes_are_side_by_side(String first, String second, String day, String time) {
		// Two classes at the same time must not cover each other
		List<List<Integer>> sides = [first, second].collect { unit ->
			def block = classOf(unit, day, time)
			assert WebUI.waitForElementVisible(block, TIMEOUT) : "The class of '${unit}' is not visible"
			int left = WebUI.getElementLeftPosition(block)
			int width = WebUI.getElementWidth(block)
			assert width > 0
			return [left, left + width]
		}.sort { it[0] }

		assert sides[0][1] <= sides[1][0] : "The classes of '${first}' and '${second}' cover each other: ${sides}"
	}
}
