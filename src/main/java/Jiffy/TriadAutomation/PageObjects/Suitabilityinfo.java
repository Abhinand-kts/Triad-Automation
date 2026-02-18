package Jiffy.TriadAutomation.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Jiffy.TriadAutomation.AbstractComponent.AbstractComponent;

public class Suitabilityinfo extends AbstractComponent {
	
	WebDriver driver;
	
	public Suitabilityinfo(WebDriver driver2){
		super(driver2);
		this.driver = driver2;
		PageFactory.initElements(driver, this);
	}
	

	//Pagefactory
	
	@FindBy(xpath="//input[@name='No']/parent::div")
	WebElement SuitabilityRadio;
	
	@FindBy(xpath="//div[text()='Source of funds']")
	WebElement SourceofFundText;
	
	
	public void GoTo() {
		driver.get("https://account-onboarding.prod.triad.platform-editor.cluster.jiffy.ai/page/advisor_queue/");
	}
	
	public Fundinginfo SelectSuitability() {
		if (SuitabilityRadio.isDisplayed() && SuitabilityRadio.isEnabled()) {
            WaitUntilElementClickable(SuitabilityRadio).click();
        }
		//waitUntilElementVisible(SuitabilityRadio).click();
		driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
        waitUntilElementVisible(SourceofFundText);
        return new Fundinginfo(driver);
	}
	

}
