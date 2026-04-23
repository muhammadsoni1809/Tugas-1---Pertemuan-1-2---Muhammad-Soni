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

WebUI.click(findTestObject('Object Repository/Page Shop/Page Add To Basket/Page View Basket/Page Checkout/Negative case/Btn_Proceed to Checkout'))

WebUI.setText(findTestObject('Object Repository/Page Shop/Page Add To Basket/Page View Basket/Page Checkout/Positive case/input_billing_first_name'), 
    '')

WebUI.click(findTestObject('Object Repository/Page Shop/Page Add To Basket/Page View Basket/Page Checkout/Positive case/input_billing_first_name'))

WebUI.setText(findTestObject('Object Repository/Page Shop/Page Add To Basket/Page View Basket/Page Checkout/Positive case/input_billing_last_name'), 
    '')

WebUI.setText(findTestObject('Object Repository/Page Shop/Page Add To Basket/Page View Basket/Page Checkout/Positive case/input_Company Name_billing_company'), 
    '')

WebUI.setText(findTestObject('Object Repository/Page Shop/Page Add To Basket/Page View Basket/Page Checkout/Positive case/input_billing_email'), 
    '')

WebUI.setText(findTestObject('Object Repository/Page Shop/Page Add To Basket/Page View Basket/Page Checkout/Positive case/input_billing_phone'), 
    '')

WebUI.setText(findTestObject('Object Repository/Page Shop/Page Add To Basket/Page View Basket/Page Checkout/Positive case/input_billing_address_1'), 
    '')

WebUI.setText(findTestObject('Object Repository/Page Shop/Page Add To Basket/Page View Basket/Page Checkout/Positive case/input_billing_address_2'), 
    '')

WebUI.setText(findTestObject('Object Repository/Page Shop/Page Add To Basket/Page View Basket/Page Checkout/Positive case/input_billing_city'), 
    '')

WebUI.setText(findTestObject('Object Repository/Page Shop/Page Add To Basket/Page View Basket/Page Checkout/Positive case/input_billing_postcode'), 
    '')

WebUI.click(findTestObject('Object Repository/Page Shop/Page Add To Basket/Page View Basket/Page Checkout/Positive case/Radio Btn_payment_method_bacs'))

WebUI.click(findTestObject('Object Repository/Page Shop/Page Add To Basket/Page View Basket/Page Checkout/Negative case/Btn_Place_Order'))

WebUI.verifyElementVisible(findTestObject('Page Shop/Page Add To Basket/Page View Basket/Page Checkout/Negative case/texterror_Billing First Name is a required field.Billing Last Name is a required field.Billing Email Address is a required field.Billing Phone is a required field.Billing Address is a required field.Billing Town City is a requ'))

