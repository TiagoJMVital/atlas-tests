package operations
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.checkpoint.CheckpointFactory
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testcase.TestCaseFactory
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.TestDataFactory
import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable

import org.openqa.selenium.WebElement
import org.openqa.selenium.WebDriver
import org.openqa.selenium.By

import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.webui.driver.DriverFactory

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObjectProperty

import com.kms.katalon.core.mobile.helper.MobileElementCommonHelper
import com.kms.katalon.core.util.KeywordUtil

import com.kms.katalon.core.webui.exception.WebElementNotFoundException

import io.cucumber.java.en.And
import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When



class Login {
 /**
* The step definitions below match with Katalon sample Gherkin steps
*/
@And("I see the login form")
def I_see_the_login_form() {
	WebUI.assertElementVisible(findTestObject('Page_ATLAS/Page_ATLAS/section_Sign inUse your ATLAS email and password'), 0)
}

@When("I enter my credentials")
def I_enter_my_credentials() {
	WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_namestudent.atlas.pt'), GlobalVariable.student_email)
	WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_Password _'), GlobalVariable.student_password)
}

@When("I enter my professor credentials")
def I_enter_my_p_credentials() {
	WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_namestudent.atlas.pt'), GlobalVariable.professor_email)
	WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_Password _'), GlobalVariable.professor_password)
}

@When("I enter my admin credentials")
def I_enter_my_a_credentials() {
	WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_namestudent.atlas.pt'), GlobalVariable.admin_email)
	WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_Password _'), GlobalVariable.admin_password)
}

@And("I click on the login button")
def I_click_on_the_login_button() {
	WebUI.click(findTestObject('Page_ATLAS/Page_ATLAS/button_Sign in'))
}

@Then("I see my student dashboard")
def I_see_my_student_dashboard() {
	WebUI.waitForElementPresent(findTestObject('Page_ATLAS/Page_ATLAS/span_Student'), 10)
	WebUI.assertElementText(findTestObject('Page_ATLAS/Page_ATLAS/span_Student'), 'Student', 0)
}

@Then("I see my professor dashboard")
def I_see_my_professor_dashboard() {
	WebUI.waitForElementPresent(findTestObject('Page_ATLAS/Page_ATLAS/span_Professor'), 10)
	WebUI.assertElementText(findTestObject('Page_ATLAS/Page_ATLAS/span_Professor'), 'Professor', 0)
}

@Then("I see my admin dashboard")
def I_see_my_admin_dashboard() {
	WebUI.waitForElementPresent(findTestObject('Page_ATLAS/Page_ATLAS/span_Administrator'), 10)
	WebUI.assertElementText(findTestObject('Page_ATLAS/Page_ATLAS/span_Administrator'), 'Administrator', 0)
}

@When("I enter a invalid email")
def I_enter_a_invalid_email() {
	WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_namestudent.atlas.pt'), 'invalidEmail')
}

@Then("I see the invalid email error")
def I_see_the_invalid_email_error() {
	WebUI.assertElementVisible(findTestObject('Page_ATLAS/Page_ATLAS/p_login-email-message'), 0)
}

@When("I enter a non existing email")
def I_enter_a_non_existing_email() {
	WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_namestudent.atlas.pt'), 'notAnEmail@email.com')
}

@And("I enter an incorret password")
def I_enter_an_incorret_password() {
	WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_Password _'), 'Vl2156Mg+xc=')
}

@Then("I see the wrong credentials error")
def I_see_the_wrong_credentials_error() {
	WebUI.assertElementVisible(findTestObject('Object Repository/Page_ATLAS/Page_ATLAS/div_Email or password is incorrectCheck you_951ca4'), 0)
}

@When("I click on the login button without credentials")
def I_click_on_the_login_button_without_credentials() {
	WebUI.click(findTestObject('Page_ATLAS/Page_ATLAS/button_Sign in'))
}

@Then("I see the blank credentials error")
def I_see_the_blank_credentials_error() {
	WebUI.assertElementVisible(findTestObject('Page_ATLAS/Page_ATLAS/p_login-email-message'), 0)
	WebUI.assertElementVisible(findTestObject('Page_ATLAS/Page_ATLAS/p_login-password-message'), 0)
}


 
}