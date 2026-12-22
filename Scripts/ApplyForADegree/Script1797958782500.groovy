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

WebUI.setEncryptedText(findTestObject('Page_ATLAS/input_Password _'), '6sM+U/Y5I78mmVEU4mthYLOjzeROEq33Ha31U7zB0Vo=')

WebUI.click(findTestObject('Page_ATLAS/button_Sign in'))

WebUI.click(findTestObject('Page_ATLAS/span_Degrees  applications'))

WebUI.rightClick(findTestObject('Page_ATLAS/button_Apply'))

WebUI.rightClick(findTestObject('Page_ATLAS/div_HomeDegrees  applicationsMCMarco CostaStude'))

WebUI.click(findTestObject('Page_ATLAS/button_Apply_1'))

WebUI.setText(findTestObject('Page_ATLAS/textarea_Motivation _'), 'some motivation')

WebUI.click(findTestObject('Page_ATLAS/button_Submit application'))

WebUI.setText(findTestObject('Page_ATLAS/textarea_Motivation _'), 'some motivation with a lot of characteres. End of motivation')

WebUI.click(findTestObject('Page_ATLAS/button_Submit application'))

WebUI.rightClick(findTestObject('Page_ATLAS/div_Application submittedTest-degree2  Referenc'))

WebUI.assertElementVisible(findTestObject('Page_ATLAS/div_Application submittedTest-degree2  Referenc_1'), 0)

WebUI.rightClick(findTestObject('Page_ATLAS/span_Submitted'))

WebUI.assertElementText(findTestObject('Page_ATLAS/span_Submitted'), 'Submitted', 0)

WebUI.rightClick(findTestObject('Page_ATLAS/td_Test-degree2'))

WebUI.assertElementText(findTestObject('Page_ATLAS/td_Test-degree2'), 'Test-degree2', 0)

WebUI.closeBrowser()

