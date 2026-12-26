package operations
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import io.cucumber.java.en.And
import io.cucumber.java.en.Then
import io.cucumber.java.en.When

// FR33 - View submitted files
class ViewSubmittedFiles {

	private static final int TIMEOUT = 10

	// Name in the feature -> name of the uploaded file. It is unique per run,
	// so the test can be repeated without resetting the database
	private static final Map<String, String> uploaded = [:]

	private static String contentOf(String file) {
		return "FR33 test file ${uploaded[file]}".toString()
	}

	private static void submit(String file, boolean empty) {
		int dot = file.lastIndexOf('.')
		uploaded[file] = "${file.substring(0, dot)}-${System.currentTimeMillis()}${file.substring(dot)}".toString()

		File local = new File(System.getProperty('java.io.tmpdir'), uploaded[file])
		local.setText(empty ? '' : contentOf(file), 'UTF-8')
		local.deleteOnExit()

		def input = findTestObject('Page_ATLAS/Professor/input_submission_file')
		WebUI.waitForElementPresent(input, TIMEOUT)
		WebUI.uploadFile(input, local.absolutePath)
		WebUI.click(findTestObject('Page_ATLAS/Professor/button_submit_file'))
	}

	private static submittedFile(String file, String student) {
		return findTestObject('Page_ATLAS/Professor/div_submitted_file', [('student') : student, ('file') : uploaded[file]])
	}

	// The student side

	@And("I open the course unit {string}")
	def I_open_the_course_unit(String unit) {
		def link = findTestObject('Page_ATLAS/Professor/a_open_student_course_unit', [('unit') : unit])
		WebUI.waitForElementClickable(link, TIMEOUT)
		WebUI.click(link)
	}

	@When("I submit the file {string}")
	def I_submit_the_file(String file) {
		submit(file, false)
	}

	@When("I submit the empty file {string}")
	def I_submit_the_empty_file(String file) {
		submit(file, true)
	}

	@Then("I see that the file {string} was received")
	def I_see_that_the_file_was_received(String file) {
		assert WebUI.waitForElementVisible(findTestObject('Page_ATLAS/Professor/div_file_received', [('file') : uploaded[file]]), TIMEOUT) : "No success message after submitting '${file}'"
	}

	// The professor side

	@Then("I see the file {string} submitted by {string}")
	def I_see_the_file_submitted_by(String file, String student) {
		assert WebUI.waitForElementVisible(submittedFile(file, student), TIMEOUT) : "File '${file}' of ${student} is not in the list"
	}

	@And("I do not see the file {string} submitted by {string}")
	def I_do_not_see_the_file_submitted_by(String file, String student) {
		assert WebUI.waitForElementNotPresent(submittedFile(file, student), 2) : "File '${file}' should not be in the list of ${student}"
	}

	@When("I download the file {string}")
	def I_download_the_file(String file) {
		def button = findTestObject('Page_ATLAS/Professor/button_download_file', [('file') : uploaded[file]])
		WebUI.scrollToElement(button, TIMEOUT)
		WebUI.click(button)
	}

	@Then("the downloaded file {string} is the one the student submitted")
	def the_downloaded_file_is_the_one_the_student_submitted(String file) {
		File downloaded = new File(System.getProperty('user.home') + '/Downloads', uploaded[file])

		for (int i = 0; i < 15 && !downloaded.exists(); i++) {
			WebUI.delay(1)
		}

		assert downloaded.exists() : "File '${file}' was not downloaded"
		String content = downloaded.getText('UTF-8')
		downloaded.delete()
		assert content == contentOf(file)
	}

	@And("I can not choose the course unit {string}")
	def I_can_not_choose_the_course_unit(String unit) {
		WebUI.waitForElementVisible(findTestObject('Page_ATLAS/Professor/select_course_unit'), TIMEOUT)
		assert WebUI.waitForElementNotPresent(findTestObject('Page_ATLAS/Professor/option_course_unit', [('unit') : unit]), 2) : "The professor should not have access to '${unit}'"
	}
}
