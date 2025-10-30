import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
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
import com.kms.katalon.core.testobject.ConditionType

// Section to define variables
String url = "https://the-internet.herokuapp.com/dropdown"
int rand_id = new Random().nextInt(2) + 1
String xpath_obj1 = "//select[@id='dropdown']"
def exp_map = [1:'Option 1', 2:'Option 2']
TestObject dropdown = new TestObject('')
println("Test with dropdown: " + exp_map[rand_id])

dropdown.addProperty('xpath', ConditionType.EQUALS, xpath_obj1)
WebUI.openBrowser(url)
WebUI.click(dropdown, FailureHandling.STOP_ON_FAILURE)

WebUI.selectOptionByLabel(dropdown, exp_map[rand_id], false)
WebUI.verifyOptionSelectedByLabel(dropdown, exp_map[rand_id], false, 10)

WebUI.closeBrowser()
