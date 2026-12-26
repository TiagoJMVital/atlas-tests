import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser(null)

WebUI.navigateToUrl('http://localhost:5173/login')

WebUI.setText(findTestObject('Page_ATLAS/input_namestudent.atlas.pt'), 'marco.costa@student.atlas.pt')

WebUI.click(findTestObject('Page_ATLAS/main_ATLASSign inUse your ATLAS email and passwo'))

WebUI.setEncryptedText(findTestObject('Page_ATLAS/input_Password _'), '6sM+U/Y5I78mmVEU4mthYLOjzeROEq33Ha31U7zB0Vo=')


WebUI.click(findTestObject('Page_ATLAS/button_Sign in'))

WebUI.waitForElementVisible(findTestObject('Page_ATLAS/span_Course units'), 30)

WebUI.waitForElementClickable(findTestObject('Page_ATLAS/span_Course units'), 30)

WebUI.click(findTestObject('Page_ATLAS/span_Course units'))
WebUI.click(findTestObject('Page_ATLAS/a_Open Security and Privacy'))

WebUI.rightClick(findTestObject('Page_ATLAS/section_Course unit information'))

WebUI.assertElementVisible(findTestObject('Page_ATLAS/section_Course unit information'), 0)

WebUI.verifyTextPresent('Security and Privacy', false)

WebUI.verifyTextPresent('Rui Almeida', false)

WebUI.closeBrowser()

