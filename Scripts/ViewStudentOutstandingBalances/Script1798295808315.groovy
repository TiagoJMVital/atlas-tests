
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil

// Create reusable dynamic test objects

TestObject paymentsMenu = new TestObject('PaymentsMenu')
paymentsMenu.addProperty('css', ConditionType.EQUALS,
    'a[href="/student/payments"]')

TestObject balancesSection = new TestObject('BalancesSection')
balancesSection.addProperty('css', ConditionType.EQUALS,
    'section[aria-labelledby="balances-title"]')

TestObject balancesTitle = new TestObject('BalancesTitle')
balancesTitle.addProperty('css', ConditionType.EQUALS,
    'h2#balances-title')

TestObject balancesTable = new TestObject('BalancesTable')
balancesTable.addProperty('css', ConditionType.EQUALS,
    'section[aria-labelledby="balances-title"] table')

TestObject descriptionColumn = new TestObject('DescriptionColumn')
descriptionColumn.addProperty('xpath', ConditionType.EQUALS,
    "//section[@aria-labelledby='balances-title']//table//thead//th[normalize-space(.)='Description']")

// Start browser

WebUI.openBrowser('')

try {

    WebUI.maximizeWindow()

    // Step 1: Log in as a student

    WebUI.navigateToUrl('http://localhost:5173/login')

    WebUI.setText(
        findTestObject('Page_ATLAS/input_namestudent.atlas.pt'),
        'marco.costa@student.atlas.pt'
    )

WebUI.setEncryptedText(findTestObject('Page_ATLAS/input_Password _'), '6sM+U/Y5I78mmVEU4mthYLOjzeROEq33Ha31U7zB0Vo=')

    WebUI.click(
        findTestObject('Page_ATLAS/button_Sign in')
    )

    // Step 2: Access the Payments page

    assert WebUI.waitForElementVisible(paymentsMenu, 30) :
        'Payments navigation menu is not visible.'

    assert WebUI.waitForElementClickable(paymentsMenu, 30) :
        'Payments navigation menu is not clickable.'

    WebUI.click(paymentsMenu)

    // Step 3: Verify the Outstanding balances section

    assert WebUI.waitForElementVisible(balancesSection, 30) :
        'Outstanding balances section is not visible.'

    assert WebUI.waitForElementVisible(balancesTitle, 30) :
        'Outstanding balances title is not visible.'

    WebUI.verifyElementText(
        balancesTitle,
        'Outstanding balances'
    )

    KeywordUtil.logInfo(
        'PASS: Outstanding balances section is visible.'
    )

    // Step 4: Verify the balances table

    assert WebUI.waitForElementPresent(balancesTable, 30) :
        'Outstanding balances table does not exist.'

    assert WebUI.waitForElementVisible(balancesTable, 30) :
        'Outstanding balances table is not visible.'

    KeywordUtil.logInfo(
        'PASS: Outstanding balances table exists and is visible.'
    )

    // Step 5: Verify the Description column

    assert WebUI.waitForElementPresent(descriptionColumn, 30) :
        'Description column does not exist.'

    assert WebUI.waitForElementVisible(descriptionColumn, 30) :
        'Description column is not visible.'

    WebUI.verifyElementText(
        descriptionColumn,
        'Description'
    )

    KeywordUtil.logInfo(
        'PASS: Description column exists and is visible.'
    )

    // Step 6: Report test results

    KeywordUtil.logInfo('========== FR24 SUMMARY ==========')
    KeywordUtil.logInfo('Payments navigation: Verified')
    KeywordUtil.logInfo('Outstanding balances section: Verified')
    KeywordUtil.logInfo('Outstanding balances table: Verified')
    KeywordUtil.logInfo('Description column: Verified')
    KeywordUtil.logInfo('Table row count: Not restricted')
    KeywordUtil.logInfo('Other table columns: Not restricted')
    KeywordUtil.logInfo('Payment amounts: Not validated')
    KeywordUtil.logInfo('Due dates: Not validated')
    KeywordUtil.logInfo('Payment statuses: Not validated')
    KeywordUtil.logInfo('==================================')

    KeywordUtil.markPassed(
        'FR24: Student outstanding balances successfully verified.'
    )

} finally {

    WebUI.closeBrowser()

}
