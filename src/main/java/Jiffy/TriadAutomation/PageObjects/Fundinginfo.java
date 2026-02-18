package Jiffy.TriadAutomation.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Jiffy.TriadAutomation.AbstractComponent.AbstractComponent;

public class Fundinginfo extends AbstractComponent{
	
	WebDriver driver;
	
	public Fundinginfo(WebDriver driver2){
		super(driver2);
		this.driver = driver2;
		PageFactory.initElements(driver, this);
	}
	

	//Pagefactory
	
	@FindBy(xpath="//div[text()='Source of funds']/parent::div/following-sibling::div")
	WebElement SourceOfFund;
	
	@FindBy(xpath="//div[text()='Gifts']")
	WebElement SourceOfFundValue;
	
	@FindBy(xpath="//div[text()='Wire Transfer']")
	WebElement WireTransfer;
	
	@FindBy(xpath="//input[contains(@name,'wireAmount')]")
	WebElement Amount;
	
	@FindBy(xpath="//div[text()='Identify a trusted contact at this time*']")
	WebElement TrstText;
	
	public Trustedinfo SelectFunding() {
		waitUntilElementVisible(SourceOfFund).click();
		SourceOfFundValue.click();
		SourceOfFund.click();
		WireTransfer.click();
		Amount.sendKeys("8500");
		driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
		waitUntilElementVisible(TrstText);
		return new Trustedinfo(driver);
	}
	

}
