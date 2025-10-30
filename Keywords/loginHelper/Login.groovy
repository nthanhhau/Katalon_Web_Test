package loginHelper

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.TestObject

import com.kms.katalon.core.util.KeywordUtil

class Login {

	@Keyword
	def enterUsername(String user, TestObject obj) {
		try {

			WebUI.verifyElementPresent(obj, 10)
			WebUI.click(obj)
			WebUI.setText(obj, user)
		} catch (Exception e) {
			KeywordUtil.markErrorAndStop("Not found the object to fill value into")
		}
	}

	@Keyword
	def enterPassword(String pwd, TestObject obj) {
		try {
			WebUI.verifyElementPresent(obj, 10)
			WebUI.click(obj)
			WebUI.setText(obj, pwd)
		} catch (Exception e) {
			KeywordUtil.markError("Not found the object to fill value into")
		}
	}

	@Keyword
	def submit(TestObject obj) {
		WebUI.verifyElementPresent(obj, 10)
		WebUI.click(obj)
	}
}
