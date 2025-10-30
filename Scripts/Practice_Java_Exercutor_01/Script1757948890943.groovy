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
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor

// Section to define variables
String Url = 'https://the-internet.herokuapp.com/large'

String XpathTest = '//*[@id="page-footer"]//div[@style]'

TestObject FtText = new TestObject('FooterText')

// Navigate to  the test page
WebUI.openBrowser('')

WebUI.navigateToUrl(Url)

FtText.addProperty('xpath', ConditionType.EQUALS, XpathTest)

WebUI.verifyElementNotInViewport(FtText, 10, FailureHandling.STOP_ON_FAILURE)

assert true == false

// Scroll to the footer
def Driver = DriverFactory.getWebDriver()

JavascriptExecutor js = (JavascriptExecutor) Driver

js.executeScript('window.scrollTo(0, document.body.scrollHeight);')

// Try to get the footer text after scrolling page
WebUI.verifyElementInViewport(FtText, 10, FailureHandling.STOP_ON_FAILURE)

ActText = WebUI.getText(FtText, FailureHandling.CONTINUE_ON_FAILURE)

println(ActText)

//WebUI.closeBrowser()

// Open another link
String Url1 = 'https://the-internet.herokuapp.com/add_remove_elements/'

String XpathTest1 = '//button[text()="Add Element"]'

String XpathTest2 = '//button[text()="Delete"]'

TestObject AddBtn = new TestObject('button')

TestObject DelBtn = new TestObject('DelButton')

// Navigate to page and click button using Java executor
WebUI.openBrowser(Url1)

AddBtn.addProperty('xpath', ConditionType.EQUALS, XpathTest1)

DelBtn.addProperty('xpath', ConditionType.EQUALS, XpathTest2)

WebUI.verifyElementNotPresent(DelBtn, 5)

WebUI.jsClick(AddBtn)

// Verify Delete button is visiable after clicking Add button
WebUI.verifyElementPresent(DelBtn, 5)

WebUI.closeBrowser()

