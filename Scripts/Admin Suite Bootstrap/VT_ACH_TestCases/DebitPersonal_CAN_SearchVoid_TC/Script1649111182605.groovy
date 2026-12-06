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

import com.kms.katalon.core.configuration.RunConfiguration as RC




//#################################################
//
//This Test Case does an ACH Personla Debit Entry
//using VT-DebitData-NoCF-Generic Data file
//and will execute for QA, Demo, Upgrade and Production
//bootstrap Virtual Terminal
//Environment needs to be selected for executing
//in each environment.
//#################################################



String path_Dashboard = "Object Repository/AdminSuiteBootstrap_Pages/Dashboard_Bootstrap/"
String path_VT = "Object Repository/AdminSuiteBootstrap_Pages/VT_Bootstrap/IssueTransactions/"
String path_Receipt = "Object Repository/AdminSuiteBootstrap_Pages/VT_Bootstrap/Receipt/"
String path_CCSearch = "Object Repository/AdminSuiteBootstrap_Pages/VT_Bootstrap/CCCreditOrVoidSearch/"
String path_SearchResults = "Object Repository/AdminSuiteBootstrap_Pages/VT_Bootstrap/SearchResults/"
String path_TranxDetails = "Object Repository/AdminSuiteBootstrap_Pages/VT_Bootstrap/TransactionDetails/"
String path_DebitPersonal = "Object Repository/AdminSuiteBootstrap_Pages/VT_Bootstrap/ACHPersonal/"



String li_1 = GlobalVariable.vpos_Prefix
String li_2 = "/transactions/AuthCapForm/"
def executionProfile = RC.getExecutionProfile()
System.out.println ("executionProfile : " + executionProfile)
String appName, appID, cardNameV, al1V, al2V, zipV, accType, last4V

String resText = "Fail"
//String datText = today
String resColumn = "Result"
String datCloumn = "Date"
//String fileLoc = "C:\\KatalonData\\Bootstrap\\VT-ACH-Data.xlsx"
String fileLoc = "KatalonData/Bootstrap/VT-Misc-Data.xlsx"
def numOfRows, dataFile, nameSheet


	
	nameSheet = "Debit-CAN"
	numOfRows = findTestData('QA/Bootstrap/VT-ACH-TestData/VT-DebitVoidSearchCAN').getRowNumbers()
	println("Number of Records: " + numOfRows)
	dataFile = "QA/Bootstrap/VT-ACH-TestData/VT-DebitVoidSearchCAN"
	
	
	
	// For each row in the spreadsheet, execute the given steps
	for (def row = 1; row <= numOfRows; row++)
		{
		
			ExecuteTC = findTestData(dataFile).getValue('Execute', row)
			System.out.println('Value of Execute is : ' + ExecuteTC)
			
			
			switch(executionProfile)
			{
				case "QAProfile":
						 appName = findTestData(dataFile).getValue('AppNameQA', row)
						 appID = findTestData(dataFile).getValue('AppIDQA', row)
				break
				
				case "QA2Profile":
						appName = findTestData(dataFile).getValue('AppNameQA', row)
						appID = findTestData(dataFile).getValue('AppIDQA', row)
				break
				
				case "DemoProfile":
						appName = findTestData(dataFile).getValue('AppNameDemo', row)
						appID = findTestData(dataFile).getValue('AppIDDemo', row)
				break
				
				case "Production":
						appName = findTestData(dataFile).getValue('AppNameProd', row)
						appID = findTestData(dataFile).getValue('AppIDProd', row)
				break
				
				case "Upgrade":
						appName = findTestData(dataFile).getValue('AppNameProd', row)
						appID = findTestData(dataFile).getValue('AppIDProd', row)
				break
			}
			
			
			
			String hrefAppID = li_1 + appID + li_2
			String hrefApp = li_1 + appID + "/"
			println("hrefApp : " + hrefApp)
			
			if (ExecuteTC.equalsIgnoreCase("Y"))
				{
					System.out.println('Begin Record Number: ' + row)
		
					Date today = new Date()
					println (today)
					String datText = today
					
					CustomKeywords.'adminSuiteBootstrap.loginFunctionality.login_AdminSuite'()
					
										
					WebUI.click(findTestObject(path_Dashboard + appName))
					Thread.sleep(2000)
					
					WebUI.click(findTestObject(path_VT + 'button_Debit'))
					Thread.sleep(2000)
					
					WebUI.click(findTestObject(path_VT + 'a_Personal'))
					WebUI.delay(5)
					
					WebUI.setText(findTestObject(path_DebitPersonal + 'input_clientAccountNumber'), 'CAN555ab')
					WebUI.setText(findTestObject(path_DebitPersonal + 'input_confirmAccountNumber'), '25362145')
						
						
					CustomKeywords.'adminSuiteBootstrap.debitPersonalsetData.debitPersonal_DataDriven'(row,dataFile)
					WebUI.delay(5)
					
						
						if (WebUI.verifyTextPresent('Transaction Successful', true))
						{
						/*
						 * def sdf = WebUI.getText(findTestObject(path_Receipt +
						 * 'td_AutoNoC031622113752957Ahm'))
						 * 
						 * 
						 * System.out.println('sdf: ' + sdf)
						 * 
						 * //def remID = sdf.substring(55, 81).trim()
						 * 
						 * def remID = sdf
						 * 
						 * System.out.println('remID: ' + remID)
						 */
				
				
							WebUI.click(findTestObject(path_Receipt + 'button_Continue'))
							WebUI.delay(5)
				
							//WebUI.click(findTestObject(path_VT + 'button_CCCreditOrVoid'))
							WebUI.click(findTestObject(path_VT + 'a_Search Transactions'))
							WebUI.delay(5)
				
							WebUI.selectOptionByLabel(findTestObject(path_CCSearch + 'select_SearchBy'),'Client Account Number' , false)
							WebUI.setText(findTestObject(path_CCSearch + 'input_Search By_searchValue'),'CAN555ab')
							WebUI.click(findTestObject(path_CCSearch + 'button_Submit'))
							WebUI.delay(5)
				
					
									
							//def fgr = WebUI.getText(findTestObject(path_SearchResults + 'div_Payment ID'))
							//def payID = fgr.substring(89,98).trim()
							//System.out.println('payID: '+payID)
					
							//def remIDLink = WebUI.modifyObjectProperty(findTestObject(path_SearchResults + 'button_PaymentID'),'text','equals',payID,true)
							//WebUI.click(remIDLink)
					
							WebUI.click(findTestObject(path_SearchResults + 'button_PaymentID'))
							WebUI.delay(5)
					
							WebUI.verifyTextPresent('Tender Type', true)
							
							WebUI.verifyTextPresent('Transaction Type', true)
							
							WebUI.verifyTextPresent('Transaction Posted by', true)
							WebUI.verifyTextPresent('iahmed', true)
							WebUI.verifyTextPresent('Debit', true)
							
					
							WebUI.click(findTestObject(path_TranxDetails + 'a_Void this transaction'))
							WebUI.delay(5)
							
							WebUI.verifyTextPresent('The following transaction will be voided', true)
							WebUI.verifyTextPresent('Please press submit to continue', true)
							
							WebUI.click(findTestObject(path_TranxDetails + 'button_Submit'))
							WebUI.delay(5)
							
							//WebUI.verifyTextPresent('Transaction Successful', true)
							

							if (WebUI.verifyTextPresent('Transaction Successful', true))
								{
									println "Transaction Successful text is present on the Receipt page for Credit Transaction"
									WebUI.verifyTextPresent('Transaction Type', true)
									WebUI.verifyTextPresent('Void', true)
									System.out.println('Pass Record Number: ' + row)
									resText = "Pass"
									CustomKeywords.'pages.WriteExcel.demoKey'(resText,datText,resColumn,datCloumn,fileLoc,nameSheet,row)
								}
								else
								{
									println "Transaction Successful text is not present on the Receipt page for Credit Transaction"
									System.out.println('Fail Record Number: ' + row)
									resText = "Fail"
									CustomKeywords.'pages.WriteExcel.demoKey'(resText,datText,resColumn,datCloumn,fileLoc,nameSheet,row)
								}
							
							
						}
						
						
						
					
					WebUI.closeBrowser()
				}
		}


