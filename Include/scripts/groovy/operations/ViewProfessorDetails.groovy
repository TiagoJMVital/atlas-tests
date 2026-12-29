
package operations

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.util.KeywordUtil

import io.cucumber.java.en.When
import io.cucumber.java.en.Then
import io.cucumber.java.en.And

import org.openqa.selenium.By
import org.openqa.selenium.WebElement

import java.util.Collections

class ViewProfessorDetails {

	private static final String BASE = 'Page_ATLAS/'
	private static final int TIMEOUT = 10

	private int dashboardProfessorCount = 0

	private List<String> professorEmails = []

	private WebElement getFacultyTable() {

		WebUI.waitForElementVisible(
			findTestObject(BASE + 'table_FacultyStaff-f39'),
			TIMEOUT,
			FailureHandling.STOP_ON_FAILURE
		)

		return WebUI.findWebElement(
			findTestObject(BASE + 'table_FacultyStaff-f39'),
			TIMEOUT
		)
	}

	@When("I retrieve the professor count from the administrator dashboard")
	def retrieveProfessorCount() {

		def dashboardCount = findTestObject(
			BASE + 'div_ProfessorsCount-f39'
		)

		WebUI.waitForElementVisible(
			dashboardCount,
			TIMEOUT,
			FailureHandling.STOP_ON_FAILURE
		)

		String countText = WebUI.getText(
			dashboardCount
		).trim()

		assert countText ==~ /\d+/ :
			"Invalid professor count on dashboard: ${countText}"

		dashboardProfessorCount = countText.toInteger()

		KeywordUtil.logInfo(
			"Dashboard professor count: ${dashboardProfessorCount}"
		)
	}

	@And("I navigate to the faculty and staff page")
	def navigateToFacultyStaff() {

		def facultyLink = findTestObject(
			BASE + 'a_FacultyStaff-f39'
		)

		WebUI.waitForElementClickable(
			facultyLink,
			TIMEOUT,
			FailureHandling.STOP_ON_FAILURE
		)

		WebUI.click(facultyLink)
	}

	@Then("the faculty and staff table is displayed")
	def verifyFacultyStaffTable() {

		WebUI.waitForElementVisible(
			findTestObject(BASE + 'table_FacultyStaff-f39'),
			TIMEOUT,
			FailureHandling.STOP_ON_FAILURE
		)

		WebUI.verifyElementVisible(
			findTestObject(BASE + 'table_FacultyStaff-f39'),
			FailureHandling.STOP_ON_FAILURE
		)
	}

	@And("the number of active professors matches the dashboard count")
	def verifyActiveProfessorCount() {

		WebElement table = getFacultyTable()

		List<WebElement> activeRows = table.findElements(
			By.xpath(
				".//tbody/tr[" +
				"td[@data-label='Role' and normalize-space(.)='Professor']" +
				" and " +
				"td[@data-label='Status' and normalize-space(.)='Active']" +
				"]"
			)
		)

		int activeProfessorCount = activeRows.size()

		KeywordUtil.logInfo(
			"Active professors in table: ${activeProfessorCount}"
		)

		assert activeProfessorCount == dashboardProfessorCount :
			"Professor count mismatch. Dashboard: ${dashboardProfessorCount}, Table: ${activeProfessorCount}"

		if (dashboardProfessorCount == 0) {

			List<WebElement> allProfessorRows = table.findElements(
				By.xpath(
					".//tbody/tr[td[@data-label='Role' and normalize-space(.)='Professor']]"
				)
			)

			assert allProfessorRows.isEmpty() :
				"Dashboard shows zero professors but professor rows exist"
		}

		KeywordUtil.logInfo(
			"Dashboard and table professor counts match."
		)
	}

	@And("all professors have an enabled View details button")
	def verifyProfessorButtons() {

		professorEmails.clear()

		WebElement table = getFacultyTable()

		List<WebElement> professorRows = table.findElements(
			By.xpath(
				".//tbody/tr[td[@data-label='Role' and normalize-space(.)='Professor']]"
			)
		)

		KeywordUtil.logInfo(
			"Total professor rows: ${professorRows.size()}"
		)

		if (professorRows.isEmpty()) {

			assert dashboardProfessorCount == 0 :
				"No professor rows found despite a positive dashboard count"

			KeywordUtil.logInfo(
				"No professors available. Button validation is not applicable."
			)

			return
		}

		for (WebElement row : professorRows) {

			String email = row.findElement(
				By.xpath("./td[@data-label='Email']")
			).getText().trim()

			assert !email.isEmpty() :
				"Professor email is missing"

			List<WebElement> buttons = row.findElements(
				By.xpath(
					".//button[normalize-space(.)='View details']"
				)
			)

			assert buttons.size() == 1 :
				"Expected one View details button for professor: ${email}"

			WebElement button = buttons.get(0)

			assert button.isDisplayed() :
				"View details button is not visible for: ${email}"

			assert button.isEnabled() :
				"View details button is disabled for: ${email}"

			assert !professorEmails.contains(email) :
				"Duplicate professor email found: ${email}"

			professorEmails.add(email)

			KeywordUtil.logInfo(
				"View details button validated for: ${email}"
			)
		}
	}

	@And("I can view and validate the details of at least four professors or all if fewer are available")
	def validateProfessorDetails() {

		if (professorEmails.isEmpty()) {

			assert dashboardProfessorCount == 0 :
				"No professors available for detail validation"

			KeywordUtil.logInfo(
				"No professors registered. Detail validation is not applicable."
			)

			return
		}

		List<String> selectedEmails = new ArrayList<>(
			professorEmails
		)

		Collections.shuffle(selectedEmails)

		int numberToCheck = Math.min(
			4,
			selectedEmails.size()
		)

		KeywordUtil.logInfo(
			"Professors selected for detail validation: ${numberToCheck}"
		)

		for (int i = 0; i < numberToCheck; i++) {

			String expectedEmail = selectedEmails.get(i)

			def detailsButton = findTestObject(
				BASE + 'button_SelectedProfessorDetails-f39',
				['professorEmail': expectedEmail]
			)

			WebUI.waitForElementClickable(
				detailsButton,
				TIMEOUT,
				FailureHandling.STOP_ON_FAILURE
			)

			WebUI.click(detailsButton)

			WebUI.waitForElementVisible(
				findTestObject(BASE + 'h1_ProfessorDetails-f39'),
				TIMEOUT,
				FailureHandling.STOP_ON_FAILURE
			)

			WebUI.verifyElementVisible(
				findTestObject(BASE + 'h1_ProfessorDetails-f39'),
				FailureHandling.STOP_ON_FAILURE
			)

			WebUI.verifyElementVisible(
				findTestObject(BASE + 'section_PersonalInformation-f39'),
				FailureHandling.STOP_ON_FAILURE
			)

			def emailObject = findTestObject(
				BASE + 'dd_ProfessorEmailDetails-f39'
			)

			WebUI.waitForElementVisible(
				emailObject,
				TIMEOUT,
				FailureHandling.STOP_ON_FAILURE
			)

			String actualEmail = WebUI.getText(
				emailObject
			).trim()

			assert actualEmail == expectedEmail :
				"Professor email mismatch. Expected: ${expectedEmail}, Actual: ${actualEmail}"

			KeywordUtil.logInfo(
				"Professor details successfully validated: ${actualEmail}"
			)

			def backButton = findTestObject(
				BASE + 'btn_BackToFacultyStaff-f39'
			)

			WebUI.waitForElementClickable(
				backButton,
				TIMEOUT,
				FailureHandling.STOP_ON_FAILURE
			)

			WebUI.click(backButton)

			WebUI.waitForElementVisible(
				findTestObject(BASE + 'table_FacultyStaff-f39'),
				TIMEOUT,
				FailureHandling.STOP_ON_FAILURE
			)
		}

		KeywordUtil.logInfo(
			"Successfully validated ${numberToCheck} of ${professorEmails.size()} professors."
		)
	}
}
