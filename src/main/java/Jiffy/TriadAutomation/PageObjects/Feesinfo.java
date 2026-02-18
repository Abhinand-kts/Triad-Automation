package Jiffy.TriadAutomation.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Jiffy.TriadAutomation.AbstractComponent.AbstractComponent;

public class Feesinfo extends AbstractComponent{
	
	WebDriver driver;
	
	public Feesinfo(WebDriver driver2){
		super(driver2);
		this.driver = driver2;
		PageFactory.initElements(driver, this);
	}
	

	//Pagefactory

	
	@FindBy(xpath="//div[contains(@class,'selection')]//div[@data-componentname='Radiobutton']//input[@type='radio']/parent::div")
	List<WebElement> fee;
	@FindBy(xpath="//div[text()='Identity documents']")
	WebElement DocumentText;
	
	public Documentinfo SelectFee() {
	    for (WebElement radio : fee) {
	        if (radio.isDisplayed() && radio.isEnabled()) {
	            WaitUntilElementClickable(radio).click();
	            break; // click only the first visible one
	        }
	    };
	    driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
	    waitUntilElementVisible(DocumentText);
	    return new Documentinfo(driver);
	}

	
	
	

}
