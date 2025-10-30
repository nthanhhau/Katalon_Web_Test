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

int id = new Random().nextInt(2) + 1

String url = 'https://the-internet.herokuapp.com/'

String xpath_obj = "//*[text()='A/B Testing']"

String xpath_body = "//body"

String xpath_dropdown = "//*[text()='Dropdown']"

TestObject link_obj = new TestObject("")

link_obj.addProperty('xpath', ConditionType.EQUALS, xpath_obj)

TestObject content = new TestObject("")

content.addProperty('xpath', ConditionType.EQUALS, xpath_body)

WebUI.openBrowser(url)

WebUI.click(link_obj)

title = WebUI.getWindowTitle()
println(title)
WebUI.verifyMatch(title, "The Internet", false)

before_url = WebUI.getUrl()
String bef_pageText = WebUI.getText(content)
println(bef_pageText)

WebUI.refresh()

curr_url = WebUI.getUrl()
String curr_pageText = WebUI.getText(content)
println(curr_pageText)

WebUI.verifyMatch(before_url, curr_url, false)
WebUI.verifyMatch(bef_pageText, curr_pageText, false)

WebUI.back()
home_url = WebUI.getUrl()
WebUI.verifyMatch(home_url, url, false)

WebUI.forward()
curr_title = WebUI.getWindowTitle()
WebUI.verifyMatch(curr_title, title, false)

WebUI.back()
link_obj.getProperties().clear()
link_obj.addProperty('xpath', ConditionType.EQUALS, xpath_dropdown)
WebUI.click(link_obj)

curr_title = WebUI.getWindowTitle()
println(curr_title)
WebUI.verifyMatch(curr_title, "The Internet", false)

WebUI.closeBrowser()

WebUI.openBrowser('')
WebUI.navigateToUrl(url)
home_url = WebUI.getUrl()
WebUI.verifyMatch(home_url, url, false)
WebUI.closeBrowser()


