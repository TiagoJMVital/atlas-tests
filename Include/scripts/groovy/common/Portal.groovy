package common
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable

import io.cucumber.java.en.And
import io.cucumber.java.en.Then
import io.cucumber.java.en.When

// Steps that work on any page of the portal: sign in by name, menu, messages
// and the administrator actions that prepare the data of a test
class Portal {

	private static final int TIMEOUT = 10

	// Professors registered during the run: full name -> email
	private static final Map<String, String> newProfessors = [:]

	// Full name -> email. The default professor of the profile is Rui Almeida and the
	// default student is Marco Costa. All of them are created by the database seed.
	private static String emailOf(String name) {
		Map<String, String> emails = [
			'Rui Almeida'   : GlobalVariable.professor_email,
			'Sofia Marques' : 'sofia.marques@atlas.pt',
			'Marco Costa'   : GlobalVariable.student_email,
			'Beatriz Rocha' : 'beatriz.rocha@student.atlas.pt',
			'Marta Ribeiro' : GlobalVariable.admin_email
		] + newProfessors

		assert emails.containsKey(name) : "No account known for '${name}'"
		return emails[name]
	}

	private static void signIn(String name, String role, String password) {
		// The name and the role in the header prove who is signed in
		def user = findTestObject('Page_ATLAS/Professor/div_signed_in_user', [('name') : name, ('role') : role])
		boolean signedIn = false

		for (int attempt = 1; attempt <= 3 && !signedIn; attempt++) {
			if (attempt > 1) {
				KeywordUtil.logInfo("The session of ${name} was dropped after the login, trying again")
				WebUI.navigateToUrl(GlobalVariable.baseUrl)
			}
			WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_namestudent.atlas.pt'), emailOf(name))
			WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_Password _'), password)
			WebUI.click(findTestObject('Page_ATLAS/Page_ATLAS/button_Sign in'))

			if (WebUI.waitForElementVisible(user, TIMEOUT)) {
				// When the clock of Docker goes back, the backend refuses a new session
				// for up to 3 seconds and the portal returns to the login page
				WebUI.delay(3)
				signedIn = WebUI.waitForElementVisible(user, 1)
			}
		}
		assert signedIn : "${name} is not signed in as ${role}"
	}

	@And("I loggin as the professor {string}")
	def I_loggin_as_the_professor(String name) {
		signIn(name, 'Professor', GlobalVariable.professor_password)
	}

	@And("I loggin as the student {string}")
	def I_loggin_as_the_student(String name) {
		signIn(name, 'Student', GlobalVariable.student_password)
	}

	@And("I loggin as the administrator {string}")
	def I_loggin_as_the_administrator(String name) {
		signIn(name, 'Administrator', GlobalVariable.admin_password)
	}

	@And("I register the new professor {string}")
	def I_register_the_new_professor(String name) {
		// The email is unique, so the test can be repeated without resetting the database
		String email = "${name.toLowerCase().replace(' ', '.')}.${System.currentTimeMillis()}@atlas.pt".toString()

		WebUI.navigateToUrl(GlobalVariable.baseUrl + '/administrator/faculty/register-professor')
		WebUI.waitForElementVisible(registerField('full_name'), TIMEOUT)
		WebUI.setText(registerField('full_name'), name)
		WebUI.setText(registerField('email'), email)
		// 1 January 1980: the same keys in day/month and in month/day browsers
		WebUI.sendKeys(registerField('birth_date'), '01011980')
		WebUI.setText(registerField('password'), GlobalVariable.professor_password)
		WebUI.setText(registerField('confirm_password'), GlobalVariable.professor_password)
		clickButton('Register professor')

		I_see_the_message('Professor registered successfully')
		newProfessors[name] = email
	}

	private static registerField(String field) {
		return findTestObject('Page_ATLAS/Professor/input_register_professor', [('field') : field])
	}

	@And("I assign the professor {string} to the course unit {string}")
	def I_assign_the_professor_to_the_course_unit(String name, String unit) {
		I_open_the_menu('Course units')
		def details = findTestObject('Page_ATLAS/Professor/button_admin_course_unit_details', [('unit') : unit])
		WebUI.waitForElementClickable(details, TIMEOUT)
		WebUI.click(details)

		// The button is 'Change professor' when the course unit already has one
		def open = findTestObject('Page_ATLAS/Professor/button_admin_assign_professor')
		WebUI.waitForElementClickable(open, TIMEOUT)
		WebUI.click(open)

		def select = findTestObject('Page_ATLAS/Professor/select_admin_professor')
		WebUI.waitForElementVisible(select, TIMEOUT)
		WebUI.selectOptionByLabel(select, "${name} \u2014 ${emailOf(name)}".toString(), false)
		WebUI.click(open)

		def confirm = findTestObject('Page_ATLAS/Professor/button_admin_confirm_professor')
		WebUI.waitForElementClickable(confirm, TIMEOUT)
		WebUI.click(confirm)
		I_see_the_message("${name} has been assigned to ${unit}.".toString())
	}

	private static void clickButton(String label) {
		def button = findTestObject('Page_ATLAS/Professor/button_by_label', [('label') : label])
		WebUI.waitForElementClickable(button, TIMEOUT)
		WebUI.click(button)
	}

	@And("I open the menu {string}")
	def I_open_the_menu(String label) {
		def item = findTestObject('Page_ATLAS/Professor/a_menu_item', [('label') : label])
		WebUI.waitForElementClickable(item, TIMEOUT)
		WebUI.click(item)
	}

	@When("I open the page {string}")
	def I_open_the_page(String path) {
		WebUI.navigateToUrl(GlobalVariable.baseUrl + path)
	}

	@When("I reload the page")
	def I_reload_the_page() {
		WebUI.refresh()
	}

	@Then("I see the message {string}")
	def I_see_the_message(String message) {
		assert WebUI.waitForElementVisible(findTestObject('Page_ATLAS/Professor/text_message', [('message') : message]), TIMEOUT) : "Message '${message}' was not shown"
	}
}
