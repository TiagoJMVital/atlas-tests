import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.model.FailureHandling as FailureHandling

CucumberKW.runFeatureFile('Include/features/PublishEvaluationGradeSheet.feature', FailureHandling.STOP_ON_FAILURE)
