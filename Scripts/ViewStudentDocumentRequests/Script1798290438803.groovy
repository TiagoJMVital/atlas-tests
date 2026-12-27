import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil
import org.openqa.selenium.WebElement
import org.openqa.selenium.By

// Create reusable dynamic test objects

TestObject documentsMenu = new TestObject('DocumentsMenu')
documentsMenu.addProperty('css', ConditionType.EQUALS,
    'a[href="/student/documents"]')

TestObject documentCards = new TestObject('DocumentCards')
documentCards.addProperty('css', ConditionType.EQUALS,
    'article.document-card')

TestObject myRequestsSection = new TestObject('MyRequestsSection')
myRequestsSection.addProperty('css', ConditionType.EQUALS,
    'section[aria-labelledby="my-requests-title"]')

TestObject requestsTable = new TestObject('RequestsTable')
requestsTable.addProperty('css', ConditionType.EQUALS,
    'section[aria-labelledby="my-requests-title"] table')

// Initialize counters

int totalDocuments = 0
int verifiedDocuments = 0

// Open browser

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

    // Step 2: Navigate to Documents

    assert WebUI.waitForElementVisible(documentsMenu, 30) :
        'Documents navigation menu is not visible.'

    assert WebUI.waitForElementClickable(documentsMenu, 30) :
        'Documents navigation menu is not clickable.'

    WebUI.click(documentsMenu)

    assert WebUI.waitForElementVisible(documentCards, 30) :
        'No document cards are visible.'

    WebUI.verifyTextPresent('Documents', false)

    WebUI.verifyTextPresent('Request a document', false)

    // Step 3: Retrieve all available document cards dynamically

    List<WebElement> cards = WebUI.findWebElements(
        documentCards, 30
    )

    assert cards != null && !cards.isEmpty() :
        'No available document types were found.'

    totalDocuments = cards.size()

    KeywordUtil.logInfo(
        "Total available document types: ${totalDocuments}"
    )

    // Step 4: Validate each available document card

    for (int i = 0; i < totalDocuments; i++) {

        WebElement card = cards.get(i)

        assert card.isDisplayed() :
            "Document card ${i + 1} is not visible."

        // Verify document name

        List<WebElement> names = card.findElements(
            By.cssSelector('h3.document-card__name')
        )

        assert !names.isEmpty() :
            "Document name is missing in card ${i + 1}."

        WebElement nameElement = names.get(0)

        assert nameElement.isDisplayed() :
            "Document name is not visible in card ${i + 1}."

        String documentName = nameElement.getText().trim()

        assert !documentName.isEmpty() :
            "Document name is empty in card ${i + 1}."

        // Verify document description

        List<WebElement> descriptions = card.findElements(
            By.cssSelector('p.document-card__text')
        )

        assert !descriptions.isEmpty() :
            "Description is missing for ${documentName}."

        WebElement descriptionElement = descriptions.get(0)

        assert descriptionElement.isDisplayed() :
            "Description is not visible for ${documentName}."

        assert !descriptionElement.getText().trim().isEmpty() :
            "Description is empty for ${documentName}."

        // Verify Request button

        List<WebElement> requestButtons = card.findElements(
            By.cssSelector('button.document-card__button')
        )

        assert !requestButtons.isEmpty() :
            "Request button is missing for ${documentName}."

        WebElement requestButton = requestButtons.get(0)

        assert requestButton.isDisplayed() :
            "Request button is not visible for ${documentName}."

        assert requestButton.getText().trim().equals('Request') :
            "Incorrect request button label for ${documentName}."

        verifiedDocuments++

        KeywordUtil.logInfo(
            "PASS: Document card verified - ${documentName}"
        )
    }

    // Step 5: Verify My requests section

    assert WebUI.waitForElementVisible(myRequestsSection, 30) :
        'My requests section is not visible.'

    WebUI.verifyTextPresent('My requests', false)

    // Step 6: Verify the requests table is displayed

    // No validation of column names or column count.
    // No validation of row count or request details.
    // Zero, one, or multiple requests are acceptable.

    assert WebUI.waitForElementPresent(requestsTable, 30) :
        'My requests table does not exist.'

    assert WebUI.waitForElementVisible(requestsTable, 30) :
        'My requests table is not visible.'

    KeywordUtil.logInfo(
        'PASS: My requests table exists and is visible.'
    )

    // Step 7: Verify all available documents were processed

    assert verifiedDocuments == totalDocuments :
        'Not all available document cards were verified.'

    // Final test summary

    KeywordUtil.logInfo('========== FR23 SUMMARY ==========')

    KeywordUtil.logInfo(
        "Total available document types: ${totalDocuments}"
    )

    KeywordUtil.logInfo(
        "Successfully verified document types: ${verifiedDocuments}"
    )

    KeywordUtil.logInfo('My requests section: Verified')

    KeywordUtil.logInfo('My requests table: Verified')

    KeywordUtil.logInfo('Table column count: Not restricted')

    KeywordUtil.logInfo('Table row count: Not restricted')

    KeywordUtil.logInfo('Table column names: Not validated')

    KeywordUtil.logInfo('No document requests were created.')

    KeywordUtil.markPassed(
        'FR23: Student document requests successfully verified.'
    )

} finally {

    WebUI.closeBrowser()
}