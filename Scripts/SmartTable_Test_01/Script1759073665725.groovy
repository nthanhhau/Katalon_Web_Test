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
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.poi.ss.usermodel.*
import java.io.FileOutputStream
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.common.WebUiCommonHelper
import org.openqa.selenium.WebElement
import com.kms.katalon.core.util.KeywordUtil
import java.text.SimpleDateFormat

def url = "https://www.htmlelements.com/demos/table/filter-row/"

def xp_ifr = "//iframe[@class='demo-frame']"

def obj = []

def xpMap = [
	"xpId" : "//*[@data-field='id']",
	"xpPdname" : "//*[@data-field='productName']",
	"xpQuaty" : "//*[@data-field='quantity']",
	"xpPrice" : "//*[@data-field='price']",
	"xpDate" : "//*[@data-field='date']"
	]

WebUI.openBrowser('')
WebUI.navigateToUrl(url)

//go to iframe
def iframeObj = new TestObject('iframeObj')
iframeObj.addProperty('xpath', ConditionType.EQUALS, xp_ifr)
WebUI.switchToFrame(iframeObj, 10)
	
xpMap.eachWithIndex { entry, i ->
	println("key and value at ${i} => ${entry.key} : ${entry.value}")
    def testObj = new TestObject("")
    testObj.addProperty("xpath", ConditionType.EQUALS, entry.value)
    obj.add(testObj)
	
}
// write smart table to an excel file
Workbook workbook = new XSSFWorkbook()
Sheet sheet = workbook.createSheet("Smart Table")
int id_row = 0

obj.eachWithIndex { value, i ->
	List<WebElement> elements = WebUiCommonHelper.findWebElements(value, 10)
	for (WebElement e : elements) {

		Row row = sheet.getRow(id_row)
		if (row == null) {
		    row = sheet.createRow(id_row)
		}
		row.createCell(i).setCellValue(e.getText())
		id_row++
	}
	id_row = 0
}
FileOutputStream fileOut = new FileOutputStream("Data Files/Table.xlsx")
workbook.write(fileOut)
fileOut.close()
workbook.close()

void filterAndVerify (def fltOpt, def fltVal, def fltCol, def tbObj) {
	
	def xpFilter = "//*[@filter-for='" + fltCol + "']//child::*[@class='arrow']"
	def xpFilterInput = "//*[@filter-for='" + fltCol + "']//child::input"
	def xpFlterOpt = "//*[text()='" + fltOpt + "']"
	
	TestObject optObj = new TestObject("")
	optObj.addProperty("xpath", ConditionType.EQUALS, xpFilter)
	TestObject inptObj = new TestObject("")
	inptObj.addProperty("xpath", ConditionType.EQUALS, xpFilterInput)
	TestObject optObj1 = new TestObject("")
	optObj1.addProperty("xpath", ConditionType.EQUALS, xpFlterOpt)
	
	//Fill filter value
	WebUI.setText(inptObj, fltVal, FailureHandling.STOP_ON_FAILURE)
	//Click filter option
	WebUI.click(optObj, FailureHandling.STOP_ON_FAILURE)
	//Choose filter option
	WebUI.click(optObj1, FailureHandling.STOP_ON_FAILURE)
	WebUI.delay(5)
	
	FileInputStream file = new FileInputStream("Data Files/Table.xlsx")
	XSSFWorkbook workbook = new XSSFWorkbook(file)
	
	def sheet = workbook.getSheetAt(0)
	
	int rowCount = sheet.getLastRowNum()
	
	def listExpVal = []
	def listActVal = []
	def listId = []
	tbObj.eachWithIndex { value, i ->
		List<WebElement> elements = WebUiCommonHelper.findWebElements(value, 10)
		int actObjNum = elements.size()

		elements.eachWithIndex { e, idx ->
			if (idx == 0) {
				println("skip the value at index $idx")
			} else {
				if (i == 0) {
					listId.add(e.getText().toInteger())
				}
				def row = sheet.getRow(listId[idx - 1] + 1)
				def cell = row.getCell(i)
				listExpVal.add(cell.getStringCellValue())
				listActVal.add(e.getText())
				
				// verify values in product name columm that apply the filter successfully
				if (i == 1 && fltCol == 'productName') {
					assert e.getText()[0..4].contains(fltVal)

				} else if (i == 4 && fltCol == 'date') {

					// verify values in Date purchased columm that apply the filter successfully
					SimpleDateFormat dateObj = new SimpleDateFormat("d/M/yyyy")
					def baseVal = dateObj.parse(fltVal)
					def actVal = dateObj.parse(e.getText())
					
					assert actVal <= baseVal : "Actual date ${e.getText()} is after expected ${fltVal}"
				}

			}	
		}
		
		// Print list of Actual/Expected values
		println("Expected values:" + listExpVal + "\n" + "Actual values:" + listActVal)

		// verify the values is like values in excel file
		if (listExpVal.containsAll(listActVal)) {

			KeywordUtil.markPassed("The values is as expected!")
		} else {
			
			KeywordUtil.markFailed("Values mismatch:\n Expected: $listExpVal \n Actual: $listActVal")
		}
		listExpVal = []
		listActVal = []
	}
	
}

filterAndVerify("starts with", "Caffe", "productName", obj)
filterAndVerify("less than or equal", "04/15/2025", "date", obj)

WebUI.closeBrowser()
