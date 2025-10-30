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
import com.kms.katalon.core.testobject.RequestObject as Rqst
import com.kms.katalon.core.testobject.TestObjectProperty
import com.kms.katalon.core.testobject.impl.HttpTextBodyContent
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import static org.assertj.core.api.Assertions.*
import groovy.json.JsonSlurper
import com.kms.katalon.core.testobject.ConditionType

def url = "https://gorest.co.in/public/v2/users"
String ACCESS_TKN = "302638a664eb13b97f537eb1c7dc936fb07b3183b03fdb1773f61fd885eaf93e"
String user = "Brown"

Rqst Rq = new Rqst()
Rq.setRestRequestMethod("POST")
Rq.setRestUrl(url)

List<TestObjectProperty> headers = [
	new TestObjectProperty('Authorization', ConditionType.EQUALS, "Bearer 302638a664eb13b97f537eb1c7dc936fb07b3183b03fdb1773f61fd885eaf93e"),
    new TestObjectProperty('Content-Type', ConditionType.EQUALS, 'application/json')
	]
Rq.setHttpHeaderProperties(headers)

def requestBody = '''
{
  "name": "Brown",
  "email": 'Brown@example.com",
  "gender": "male",
  "status": "active"
}
'''

Rq.setBodyContent(new HttpTextBodyContent(requestBody, "UTF-8", "application/json"))

def response = WS.sendRequest(Rq)
println("respond is: " + response)

assertThat(response.getStatusCode()).isEqualTo(201)

// Parse JSON response and verify some fields
def jsonResponse = new JsonSlurper().parseText(response.getResponseText())
assertThat(jsonResponse.name).isEqualTo('Brown')
assertThat(jsonResponse.gender).isEqualTo('male')
assertThat(jsonResponse.status).isEqualTo('active')

println("User created with id: " + jsonResponse.id)
