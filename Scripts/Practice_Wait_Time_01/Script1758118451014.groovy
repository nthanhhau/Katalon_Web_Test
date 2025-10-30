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
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.JavascriptExecutor
import com.kms.katalon.core.util.KeywordUtil
import loginHelper.Login as Login
import tester.test as test

String TestPage = "https://the-internet.herokuapp.com/login"
String Obj1 = "//*[@type='tex']"
String Obj2 = "//*[@type='password']"
String Obj3 = "//*[@type='submit']"
String ExpStr = "Your username is invalid!"
String Obj4 = "//div[contains(text(), 'username is invalid')]"

TestObject UsrObj = new TestObject("UsrObj").addProperty("xpath", ConditionType.EQUALS, Obj1)
TestObject PwdObj = new TestObject("PwdObj").addProperty("xpath", ConditionType.EQUALS, Obj2)
TestObject SubmtObj = new TestObject("SubmtObj").addProperty("xpath", ConditionType.EQUALS, Obj3)
TestObject msg = new TestObject("msg").addProperty("xpath", ConditionType.EQUALS, Obj4)

//Open test page
WebUI.openBrowser(TestPage, FailureHandling.STOP_ON_FAILURE)

title = WebUI.getWindowTitle(FailureHandling.CONTINUE_ON_FAILURE)

assert title == "The Internet"
/*
WebUI.verifyElementVisible(UsrObj, FailureHandling.STOP_ON_FAILURE)
WebUI.click(UsrObj, FailureHandling.STOP_ON_FAILURE)
WebUI.setText(UsrObj, "abcdf", FailureHandling.STOP_ON_FAILURE)
WebUI.click(PwdObj, FailureHandling.STOP_ON_FAILURE)
WebUI.setText(PwdObj, "abc", FailureHandling.STOP_ON_FAILURE) */
CustomKeywords.'loginHelper.Login.enterUsername'("abc", UsrObj)
CustomKeywords.'loginHelper.Login.enterPassword'("abc@123", PwdObj)
WebUI.delay(3)
CustomKeywords.'loginHelper.Login.submit'(SubmtObj)

ErrorMsg = WebUI.getText(msg, FailureHandling.STOP_ON_FAILURE).replace('×', '').trim()

if (ErrorMsg != ExpStr) {
	KeywordUtil.markFailedAndStop("The error message is not as expected: " + ErrorMsg)
} else {
	KeywordUtil.markPassed("The error message is present")
}

WebUI.closeBrowser()

def TestPage1 = "https://practicetestautomation.com/practice-test-login/"

import com.kms.katalon.core.testdata.TestDataFactory as TestDataFactory

// Load Excel data
def loginData = TestDataFactory.findTestData("Data Files/loginData")

WebUI.openBrowser(TestPage1, FailureHandling.STOP_ON_FAILURE)
String Obj5 = "//*[@id='submit']"
TestObject SubmtObj5 = new TestObject("SubmtObj").addProperty("xpath", ConditionType.EQUALS, Obj5)

for (def i = 1; i <= loginData.getRowNumbers(); i++) {
	String username = loginData.getValue("user", i)
	String password = loginData.getValue("password", i)
	
	WebUI.setText(UsrObj, username, FailureHandling.STOP_ON_FAILURE)
	WebUI.setText(PwdObj, password, FailureHandling.STOP_ON_FAILURE)
	String a = i
	WebUI.takeScreenshot("Obj" + a, FailureHandling.CONTINUE_ON_FAILURE)
	WebUI.delay(10)
	WebUI.click(SubmtObj5, FailureHandling.STOP_ON_FAILURE)
}
