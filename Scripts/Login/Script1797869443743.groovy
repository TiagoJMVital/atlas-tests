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

WebUI.rightClick(findTestObject('Page_ATLAS/Page_ATLAS/section_Sign inUse your ATLAS email and password'))

WebUI.assertElementVisible(findTestObject('Page_ATLAS/Page_ATLAS/section_Sign inUse your ATLAS email and password'), 0)

WebUI.click(findTestObject('Page_ATLAS/Page_ATLAS/div_Email _'))

WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_namestudent.atlas.pt'), 'marco.costa@student.atlas.pt')

WebUI.setEncryptedText(findTestObject('Page_ATLAS/Page_ATLAS/input_Password _'), '6sM+U/Y5I78mmVEU4mthYLOjzeROEq33Ha31U7zB0Vo=')

WebUI.setEncryptedText(findTestObject('Page_ATLAS/Page_ATLAS/input_Password _'), '6sM+U/Y5I78mmVEU4mthYLOjzeROEq33kZBBoevMlL0=')

WebUI.click(findTestObject('Page_ATLAS/Page_ATLAS/button_Sign in'))

WebUI.rightClick(findTestObject('Page_ATLAS/Page_ATLAS/div_Email or password is incorrectCheck your det'))

WebUI.assertElementVisible(findTestObject('Page_ATLAS/Page_ATLAS/div_Email or password is incorrectCheck your det'), 0)

WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_namestudent.atlas.pt'), 'marco.costa')

WebUI.setEncryptedText(findTestObject('Page_ATLAS/Page_ATLAS/input_Password _'), 'Vl2156Mg+xc=')

WebUI.click(findTestObject('Page_ATLAS/Page_ATLAS/button_Sign in'))

WebUI.rightClick(findTestObject('Page_ATLAS/Page_ATLAS/p_login-email-message'))

WebUI.assertElementVisible(findTestObject('Page_ATLAS/Page_ATLAS/p_login-email-message'), 0)

WebUI.setEncryptedText(findTestObject('Page_ATLAS/Page_ATLAS/input_Password _'), '9NLz+4tGZcQ=')

WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_namestudent.atlas.pt'), '')

WebUI.click(findTestObject('Page_ATLAS/Page_ATLAS/button_Sign in'))

WebUI.rightClick(findTestObject('Page_ATLAS/Page_ATLAS/p_login-email-message'))

WebUI.assertElementVisible(findTestObject('Page_ATLAS/Page_ATLAS/p_login-email-message'), 0)

WebUI.rightClick(findTestObject('Page_ATLAS/Page_ATLAS/p_login-password-message'))

WebUI.assertElementVisible(findTestObject('Page_ATLAS/Page_ATLAS/p_login-password-message'), 0)

WebUI.click(findTestObject('Page_ATLAS/Page_ATLAS/input_namestudent.atlas.pt'))

WebUI.setEncryptedText(findTestObject('Page_ATLAS/Page_ATLAS/input_Password _'), '6sM+U/Y5I78mmVEU4mthYLOjzeROEq33Ha31U7zB0Vo=')

WebUI.setText(findTestObject('Page_ATLAS/Page_ATLAS/input_namestudent.atlas.pt'), 'marco.costa@student.atlas.pt')

WebUI.click(findTestObject('Page_ATLAS/Page_ATLAS/button_Sign in'))

WebUI.rightClick(findTestObject('Page_ATLAS/Page_ATLAS/span_Student'))

WebUI.assertElementVisible(findTestObject('Page_ATLAS/Page_ATLAS/span_Student'), 0)

WebUI.rightClick(findTestObject('Page_ATLAS/Page_ATLAS/span_Student'))

WebUI.assertElementText(findTestObject('Page_ATLAS/Page_ATLAS/span_Student'), 'Student', 0)

WebUI.closeBrowser()

