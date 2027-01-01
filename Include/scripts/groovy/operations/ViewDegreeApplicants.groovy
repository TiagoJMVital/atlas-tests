package operations

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.util.KeywordUtil

import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.WebDriverWait

import java.time.Duration

import internal.GlobalVariable

import io.cucumber.java.en.And
import io.cucumber.java.en.When
import io.cucumber.java.en.Then

class ViewDegreeApplicants {

    @And("I loggin as an administrator")
    def loginAsAdministrator() {

        WebUI.setText(
            findTestObject('Page_ATLAS/Page_ATLAS/input_namestudent.atlas.pt'),
            GlobalVariable.admin_email
        )

        WebUI.setText(
            findTestObject('Page_ATLAS/Page_ATLAS/input_Password _'),
            GlobalVariable.admin_password
        )

        WebUI.click(
            findTestObject('Page_ATLAS/Page_ATLAS/button_Sign in')
        )

        WebUI.waitForElementClickable(
            findTestObject('Page_ATLAS/a_DegreeProgrammes-f36'),
            15,
            FailureHandling.STOP_ON_FAILURE
        )
    }

    @When("I navigate to the degree programmes page")
    def navigateToDegreeProgrammes() {

        WebUI.click(
            findTestObject('Page_ATLAS/a_DegreeProgrammes-f36')
        )

        WebUI.waitForElementVisible(
            findTestObject('Page_ATLAS/table_DegreeProgrammes-f36'),
            15,
            FailureHandling.STOP_ON_FAILURE
        )
    }

    @Then("I can view and verify applicants for each degree programme")
    def verifyDegreeApplicants() {

        def driver = DriverFactory.getWebDriver()
        def wait = new WebDriverWait(driver, Duration.ofSeconds(15))

        By degreeRows = By.xpath(
            "//table[.//th[normalize-space()='Degree']]//tbody/tr[td[@data-label='Degree']]"
        )

        By applicantRows = By.xpath(
            "//table[.//th[normalize-space()='Applicant']]//tbody/tr[td[@data-label='Applicant']]"
        )

        By viewDegreeDetails = By.xpath(
            ".//button[normalize-space()='View details']"
        )

        By viewApplication = By.xpath(
            ".//button[normalize-space()='View application']"
        )

        By closeDetails = By.xpath(
            ".//button[normalize-space()='Close details']"
        )

        By applicationDetails = By.xpath(
            "//article[.//h3[normalize-space()='Application details']]"
        )

        int degreeCount = driver.findElements(degreeRows).size()
        int verifiedApplicants = 0

        KeywordUtil.logInfo("Total degree programmes: " + degreeCount)

        for (int i = 0; i < degreeCount; i++) {

            List<WebElement> degrees = driver.findElements(degreeRows)

            WebElement degreeRow = degrees.get(i)

            String degreeName = degreeRow.findElement(
                By.xpath("./td[@data-label='Degree']")
            ).getText().trim()

            KeywordUtil.logInfo("Checking degree: " + degreeName)

            assert degreeRow.findElements(viewDegreeDetails).size() == 1 :
                "View details button is missing"

            degreeRow.findElement(viewDegreeDetails).click()

            WebUI.waitForElementVisible(
                findTestObject('Page_ATLAS/h1_DegreeDetails-f36'),
                15,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.waitForElementClickable(
                findTestObject('Page_ATLAS/button_ViewApplicants-f36'),
                15,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.click(
                findTestObject('Page_ATLAS/button_ViewApplicants-f36')
            )

            WebUI.waitForElementVisible(
                findTestObject('Page_ATLAS/h1_DegreeApplicants-f36'),
                15,
                FailureHandling.STOP_ON_FAILURE
            )

            WebUI.waitForElementVisible(
                findTestObject('Page_ATLAS/h3_Applicants-f36'),
                15,
                FailureHandling.STOP_ON_FAILURE
            )

            int applicantCount = driver.findElements(applicantRows).size()

            KeywordUtil.logInfo(
                "Total applicants: " + applicantCount
            )

            if (applicantCount == 0) {

                KeywordUtil.logInfo(
                    "No applicants for this degree programme."
                )
            }

            for (int j = 0; j < applicantCount; j++) {

                WebElement applicantRow =
                    driver.findElements(applicantRows).get(j)

                String applicantName = applicantRow.findElement(
                    By.xpath("./td[@data-label='Applicant']")
                ).getText().trim()

                String applicantEmail = applicantRow.findElement(
                    By.xpath("./td[@data-label='Email']")
                ).getText().trim()

                String applicantStatus = applicantRow.findElement(
                    By.xpath("./td[@data-label='Status']")
                ).getText().trim()

                KeywordUtil.logInfo(
                    "Checking applicant: " + applicantName +
                    " | Status: " + applicantStatus
                )

                assert applicantRow.findElements(viewApplication).size() == 1 :
                    "View application button is missing"

                applicantRow.findElement(viewApplication).click()

                WebUI.waitForElementVisible(
                    findTestObject('Page_ATLAS/h3_ApplicationDetails-f36'),
                    15,
                    FailureHandling.STOP_ON_FAILURE
                )

                WebUI.verifyElementVisible(
                    findTestObject('Page_ATLAS/section_ApplicationDetails-f36'),
                    FailureHandling.STOP_ON_FAILURE
                )

                wait.until { d ->
                    d.findElements(applicationDetails).any {
                        it.isDisplayed() &&
                        it.getText().contains(applicantEmail)
                    }
                }

                applicantRow =
                    driver.findElements(applicantRows).get(j)

                assert applicantRow.findElements(closeDetails).size() == 1 :
                    "Button did not change to Close details"

                applicantRow.findElement(closeDetails).click()

                wait.until { d ->
                    d.findElements(applicationDetails).every {
                        !it.isDisplayed()
                    }
                }

                wait.until { d ->
                    d.findElements(applicantRows).get(j)
                        .findElements(viewApplication).any {
                            it.isDisplayed()
                        }
                }

                verifiedApplicants++

                KeywordUtil.logInfo(
                    "Applicant details verified successfully."
                )
            }

            WebUI.click(
                findTestObject('Page_ATLAS/a_DegreeProgrammes-f36')
            )

            WebUI.waitForElementVisible(
                findTestObject('Page_ATLAS/table_DegreeProgrammes-f36'),
                15,
                FailureHandling.STOP_ON_FAILURE
            )
        }

        KeywordUtil.logInfo(
            "Total degree programmes checked: " + degreeCount
        )

        KeywordUtil.logInfo(
            "Total applicants verified: " + verifiedApplicants
        )
    }
}