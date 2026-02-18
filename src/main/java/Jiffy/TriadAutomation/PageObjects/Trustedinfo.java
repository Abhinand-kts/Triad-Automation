package Jiffy.TriadAutomation.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Jiffy.TriadAutomation.AbstractComponent.AbstractComponent;

public class Trustedinfo extends AbstractComponent{
	
	WebDriver driver;
	
	public Trustedinfo(WebDriver driver2){
		super(driver2);
		this.driver = driver2;
		PageFactory.initElements(driver, this);
	}
	

	//Pagefactory
	
	@FindBy(xpath="//input[@name='No']/parent::div")
	WebElement TrustedRadio;
	@FindBy(xpath="//div[text()='Standard Fee Schedule 1']")
	WebElement FeesText;
	
	
	
	public Feesinfo SelectTrust() {
		//waitUntilElementVisible(TrustedRadio).click();
		if (TrustedRadio.isDisplayed() && TrustedRadio.isEnabled()) {
            WaitUntilElementClickable(TrustedRadio).click();
        }
		driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
		waitUntilElementVisible(FeesText);
		return new Feesinfo(driver);
		
	}
	

}
