package Jiffy.TriadAutomation;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Jiffy.TriadAutomation.Base.Base;
import Jiffy.TriadAutomation.PageObjects.Affiliationinfo;
import Jiffy.TriadAutomation.PageObjects.ClientSearch;
import Jiffy.TriadAutomation.PageObjects.Contactinfo;
import Jiffy.TriadAutomation.PageObjects.Documentinfo;
import Jiffy.TriadAutomation.PageObjects.Employmentinfo;
import Jiffy.TriadAutomation.PageObjects.Feesinfo;
import Jiffy.TriadAutomation.PageObjects.Financialinfo;
import Jiffy.TriadAutomation.PageObjects.Fundinginfo;
import Jiffy.TriadAutomation.PageObjects.LoginPage;
import Jiffy.TriadAutomation.PageObjects.MultiAccountScreen;
import Jiffy.TriadAutomation.PageObjects.Personalinfo;
import Jiffy.TriadAutomation.PageObjects.Suitabilityinfo;
import Jiffy.TriadAutomation.PageObjects.Trustedinfo;

public class StandaloneTest extends Base{
	static String UserName = "admin@jiffy.ai";
	static String Password = "Triad@1234";
	static String registrationType = "Individual";
	static String PrimaryOwner = "John Sebastian";
	
	@Test
	public void CreateNewAccount() throws InterruptedException, FileNotFoundException, IOException {
		// TODO Auto-generated method stub
		LandOnApplication();
		//---------------------------------Login page----------------------------------
		LoginPage loginpage = new LoginPage(driver);
		loginpage.loginApplication(UserName, Password);
		
		//------------------------------Search client page------------------------------
		String NameOfUser ="John Sebastian";
		ClientSearch search = new ClientSearch(driver);
		search.SearchClient(NameOfUser);
		search.selectUser(NameOfUser);//Provide the name of the user needs to be selected
		search.ClickOpenNewAccount();//Click on Open new Account Button
		
		//-------------------------------multi acnt screen-------------------------------
		MultiAccountScreen multiAccount = new MultiAccountScreen(driver);
		multiAccount.SelectDropdownValue(registrationType, PrimaryOwner);
		multiAccount.ClickProceed();//click on Proceed Button
		
		//---------------------------------Personal info-------------------------------------
		Personalinfo personal = new Personalinfo(driver);
		personal.SelectPersonalDetails();

		driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
		
		//----------------------------------contact info-------------------------------------
		Contactinfo contact = new Contactinfo(driver);
		contact.SelectContactinfo();
		//Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
		
		//----------------------------------employment info----------------------------------
		Employmentinfo employment = new Employmentinfo(driver);
		employment.SelectEmploymentinfo();
		driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
		
		//-----------------------------------affiliation--------------------------------------
		
		Affiliationinfo affilation = new Affiliationinfo(driver);
		affilation.SelectAffilationinfo();
		driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
		
		//-----------------------------------Financial profile---------------------------------
		Financialinfo financial = new Financialinfo(driver);
		financial.SelectFinancialinfo();

		driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
		
		//---------------------------------------suitability------------------------------------
		Suitabilityinfo suitability = new Suitabilityinfo(driver);
		suitability.SelectSuitability();
		driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
		
		//-----------------------------------------Funding---------------------------------------
		
		Fundinginfo funding = new Fundinginfo(driver);
		funding.SelectFunding();
		driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
		
		//-----------------------------------------Trusted----------------------------------------
		Trustedinfo trust = new Trustedinfo(driver);
		trust.SelectTrust();
		driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
		
		//------------------------------------------fees------------------------------------------
		//Thread.sleep(3000);
		Feesinfo fee = new Feesinfo(driver);
		fee.SelectFee();
		driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
		
		//------------------------------------------document--------------------------------------
		Documentinfo document = new Documentinfo(driver);
		document.SelectDocument();
		driver.findElement(By.cssSelector("#cqbos0vr5dcg2pv29n4g")).click();//save and validate
		
		//generate form
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement( By.cssSelector("#cv9ha37jkh7sj9eijqkg")))).click();
		//driver.findElement(By.cssSelector("#cv9ha37jkh7sj9eijqkg")).click();//generate form
		//driver.close();

	}

}
