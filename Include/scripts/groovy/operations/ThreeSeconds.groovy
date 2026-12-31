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



class ThreeSeconds {
 

@Then("I verify that I login within three seconds")
def I_verify_that_I_login_within_three_seconds() {
	WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_namestudent.atlas.pt'), GlobalVariable.student_email)
	WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_Password _'), GlobalVariable.student_password)

	long inicio = System.currentTimeMillis()
	WebUI.click(findTestObject('Page_ATLAS/Page_ATLAS/button_Sign in'))
	boolean apareceu = WebUI.waitForElementPresent(findTestObject('Page_ATLAS/Page_ATLAS/span_Student'), 10)
	long duracao = System.currentTimeMillis() - inicio

	println("Tempo de login: ${duracao} ms")
	assert apareceu : "O login falhou: span_Student não apareceu em 10 segundos"
	assert duracao <= 3000 : "O login demorou ${duracao} ms (máximo: 3000 ms)"
}

 
}