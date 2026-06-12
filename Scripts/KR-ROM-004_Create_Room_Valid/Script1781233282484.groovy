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

WebUI.openBrowser('')

WebUI.navigateToUrl('http://library-booking-app.test/login')

WebUI.setText(findTestObject('Page_Login  Library Booking App/input_Masukkan Email atau Nomor Induk'), '<ADMIN_EMAIL>')

WebUI.setEncryptedText(findTestObject('Page_Login  Library Booking App/input_Masukkan Kata Sandi'), '<ADMIN_PASSWORD_ENCRYPTED>')

WebUI.click(findTestObject('Page_Login  Library Booking App/button_Masuk ke akun'))

WebUI.click(findTestObject('Page_Dashboard Admin  Library Booking App/a_Ruangan'))

WebUI.click(findTestObject('Page_Kelola Ruangan  Library Booking App/a_Tambah Ruangan'))

WebUI.setText(findTestObject('Page_Tambah Ruangan  Library Booking App/input_Contoh_ Ruang Diskusi A'), 'Ruang testing')

WebUI.selectOptionByValue(findTestObject('Page_Tambah Ruangan  Library Booking App/select_jenis_ruangan'), 'Audio Visual', 
    false)

WebUI.uploadFile(findTestObject('Page_Tambah Ruangan  Library Booking App/input_image_input_1'), 'C:/path/to/room-test.png')

WebUI.setText(findTestObject('Page_Tambah Ruangan  Library Booking App/input_Contoh_ 2'), '2')

WebUI.setText(findTestObject('Page_Tambah Ruangan  Library Booking App/input_Contoh_ 10'), '5')

WebUI.setText(findTestObject('Page_Tambah Ruangan  Library Booking App/textarea_Fasilitas_ AC, Proyektor, Whiteboard'), 
    'Testing Katalon')

WebUI.click(findTestObject('Page_Tambah Ruangan  Library Booking App/button_Simpan Ruangan'))

WebUI.verifyTextPresent('Ruang testing', false)

WebUI.verifyTextPresent('Ruangan berhasil ditambahkan!', false)

WebUI.verifyTextPresent('Manajemen Ruangan', false)

WebUI.takeScreenshot()

WebUI.closeBrowser()

