package Jiffy.TriadAutomation.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Jiffy.TriadAutomation.AbstractComponent.AbstractComponent;

public class Personalinfo extends AbstractComponent{
	WebDriver driver;
	public Personalinfo(WebDriver driver) {
		super(driver);
		this.driver =driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//div[text()='Suffix']/parent::div/parent::div")
	WebElement SuffixDropdown;
	
	@FindBy(xpath="//div[@data-displaylabel='basicInfoSuffix']/div/div/div/div/div/div[contains(text(),'Sr.')]")
	WebElement SuffixValue;
	
	@FindBy(css="input[placeholder='MM/DD/YYYY']")
	WebElement DOB;
	
	@FindBy(xpath="//div[contains(text(),'Tax ID type')]/parent::div/parent::div")
	WebElement TaxIDType;
	
	@FindBy(xpath="//div[@data-componentid='SSN']/div/div/div/div/div/div[text()='SSN']")
	WebElement SSN;
	
	@FindBy(css="input[placeholder='XXX-XX-XXXX']")
	WebElement SSNValue;
	
	@FindBy(xpath="//div[contains(text(),'Citizenship status')]/parent::div/parent::div")
	WebElement Citizenship;
	
	@FindBy(xpath="//div[contains(text(),'US Citizen')]")
	WebElement CitizenshipValue;
	
	@FindBy(xpath="//div[text()='Primary phone']")
	WebElement PhoneNumberText;
	
	public Contactinfo SelectPersonalDetails() {
		waitUntilElementVisible(SuffixDropdown).click();
		SuffixValue.click();
		DOB.sendKeys("07/23/1997");
		TaxIDType.click();
		SSN.click();
		SSNValue.sendKeys("765498765");
		Citizenship.click();
		CitizenshipValue.click();
		driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
		waitUntilElementVisible(PhoneNumberText);
		return new Contactinfo(driver);
		
	}
	
}
