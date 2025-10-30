import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

def url = "https://demoqa.com/automation-practice-form"

def xpNamest = "//*[@id='firstName']"
def xpNamelst = "//*[@id='lastName']"
def xpEmail = "//*[@id='userEmail']"
def xpPhone = "//*[@id='userNumber']"
def xpDate = "//*[@id='dateOfBirthInput']"
def xpMale = "//*[text()='Male']"
def xpFemale = "//*[text()='Female']"
def xpOther = "//*[text()='Other']"
def xpSubject = "//*[@id='subjects-label']//following::input"
def xpSport = "//*[text()='Sports']"
def xpReading = "//*[text()='Reading']"
def xpMusic = "//*[text()='Music']"
def xpAddrs = "//*[@id='currentAddress']"
def xpState = "//*[@class=' css-1hwfws3']/div[text()='Select City']"
def xpSubmit = "//*[text()='Submit']"

// --- Map field và giá trị muốn nhập ---
def xpMap = [
    (xpNamest): "Nguyen",
    (xpNamelst): "TH",
    (xpEmail): "NTH@example.com",
    (xpPhone): "0123456789",
    (xpDate): "04 Mar 2025",
    (xpSubject): "Chemistry",
    (xpAddrs): "123 Main Street"
]

// Navigate to web page
WebUI.openBrowser(url)


xpMap.each { xp, value ->
    TestObject field = new TestObject().addProperty("xpath", ConditionType.EQUALS, xp)
    WebUI.setText(field, value)
}


TestObject maleObj = new TestObject().addProperty("xpath", ConditionType.EQUALS, xpMale)
WebUI.click(maleObj)


TestObject sportObj = new TestObject().addProperty("xpath", ConditionType.EQUALS, xpSport)
WebUI.click(sportObj)

TestObject readingObj = new TestObject().addProperty("xpath", ConditionType.EQUALS, xpReading)
WebUI.click(readingObj)

// --- Click Submit ---
TestObject submitObj = new TestObject().addProperty("xpath", ConditionType.EQUALS, xpSubmit)
WebUI.click(submitObj)

WebUI.closeBrowser()
