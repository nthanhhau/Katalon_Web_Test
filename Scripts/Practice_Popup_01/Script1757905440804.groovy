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
String url = "https://the-internet.herokuapp.com/windows"
String xpath_obj1 = "//*[text()='Click Here']"
TestObject test1 = new TestObject('')
String xpath_obj2 = "//body"
TestObject test2 = new TestObject('')
String exp_text = "New Window"

test1.addProperty('xpath', ConditionType.EQUALS, xpath_obj1)
WebUI.openBrowser(url)
WebUI.click(test1, FailureHandling.STOP_ON_FAILURE)

WebUI.switchToWindowIndex(1)
test2.addProperty('xpath', ConditionType.EQUALS, xpath_obj2)
String act_text = WebUI.getText(test2)
WebUI.verifyMatch(act_text, exp_text, false)

WebUI.back()
WebUI.closeBrowser()

// Interact Iframe
String url1 = "https://the-internet.herokuapp.com/iframe"
String xpath_iframe = "//iframe[@id='mce_0_ifr']"
exp_text = "Your content goes here."
TestObject iframe_test = new TestObject('')

WebUI.openBrowser(url1)
iframe_test.addProperty('xpath', ConditionType.EQUALS, xpath_iframe)
WebUI.switchToFrame(iframe_test, 10)

TestObject p_text = new TestObject('p_in_iframe')
p_text.addProperty('xpath', ConditionType.EQUALS, "//p")

String actualText = WebUI.getText(p_text)
println("Iframe text: " + actualText)

WebUI.verifyMatch(actualText, exp_text, false)


WebUI.switchToDefaultContent()
WebUI.closeBrowser()

// Alert Test
String url2 = "https://the-internet.herokuapp.com/javascript_alerts"
String xpath_test = "//button[text()='Click for JS Alert']"
String xpath_test1 = "//p[@id='result']"
String xpath_test2 = "//button[text()='Click for JS Confirm']"
String xpath_test3 = "//button[text()='Click for JS Prompt']"
exp_text = "You successfully clicked an alert"
exp_text2 = "You clicked: Ok"
exp_text3 = "You entered: Katalon"
TestObject alert_test = new TestObject('')
TestObject alert_test2 = new TestObject('')
TestObject alert_test3 = new TestObject('')
TestObject alert_result = new TestObject('')

WebUI.openBrowser(url2)
alert_test.addProperty('xpath', ConditionType.EQUALS, xpath_test)
WebUI.click(alert_test)
WebUI.acceptAlert()

alert_result.addProperty('xpath', ConditionType.EQUALS, xpath_test1)
act_text = WebUI.getText(alert_result)
WebUI.verifyMatch(act_text, exp_text, false)

alert_test2.addProperty('xpath', ConditionType.EQUALS, xpath_test2)
WebUI.click(alert_test2)
WebUI.acceptAlert()

act_text = WebUI.getText(alert_result)
WebUI.verifyMatch(act_text, exp_text2, false)

WebUI.click(alert_test2)
WebUI.dismissAlert()
act_text = WebUI.getText(alert_result)
WebUI.verifyMatch(act_text, 'You clicked: Cancel', false)

alert_test3.addProperty('xpath', ConditionType.EQUALS, xpath_test3)
WebUI.click(alert_test3)
WebUI.setAlertText('Katalon')
WebUI.acceptAlert()

act_text = WebUI.getText(alert_result)
WebUI.verifyMatch(act_text, exp_text3, false)

WebUI.closeBrowser()
