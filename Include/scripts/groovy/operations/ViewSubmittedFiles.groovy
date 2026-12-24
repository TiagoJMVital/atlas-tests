package operations
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import io.cucumber.java.en.And
import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When

// FR33 - View submitted files
class ViewSubmittedFiles {

	private static final int TIMEOUT = 10

	// Unique per run, so the test can be repeated without resetting the database
	private static String fileName
	private static String fileContent

	@Given("I submit a new file for evaluation")
	def I_submit_a_new_file_for_evaluation() {
		fileName = "atlas-fr33-${System.currentTimeMillis()}.txt".toString()
		fileContent = "FR33 test file ${fileName}".toString()

		File file = new File(System.getProperty('java.io.tmpdir'), fileName)
		file.setText(fileContent, 'UTF-8')
		file.deleteOnExit()

		def input = findTestObject('Page_ATLAS/Professor/input_submission_file')
		WebUI.waitForElementPresent(input, TIMEOUT)
		WebUI.uploadFile(input, file.absolutePath)
		WebUI.click(findTestObject('Page_ATLAS/Professor/button_submit_file'))
	}

	@Then("I see that the file was received")
	def I_see_that_the_file_was_received() {
		assert WebUI.waitForElementVisible(findTestObject('Page_ATLAS/Professor/div_file_received', [('file') : fileName]), TIMEOUT) : 'No success message after submitting the file'
	}

	@Then("I see the file submitted by {string}")
	def I_see_the_file_submitted_by(String student) {
		assert WebUI.waitForElementVisible(findTestObject('Page_ATLAS/Professor/div_submitted_file', [('student') : student, ('file') : fileName]), TIMEOUT) : "File '${fileName}' of ${student} is not in the list"
	}

	@When("I download the submitted file")
	def I_download_the_submitted_file() {
		def button = findTestObject('Page_ATLAS/Professor/button_download_file', [('file') : fileName])
		WebUI.scrollToElement(button, TIMEOUT)
		WebUI.click(button)
	}

	@Then("the downloaded file is the one the student submitted")
	def the_downloaded_file_is_the_one_the_student_submitted() {
		File downloaded = new File(System.getProperty('user.home') + '/Downloads', fileName)

		for (int i = 0; i < 15 && !downloaded.exists(); i++) {
			WebUI.delay(1)
		}

		assert downloaded.exists() : "File '${fileName}' was not downloaded"
		String content = downloaded.getText('UTF-8')
		downloaded.delete()
		assert content == fileContent
	}
}
