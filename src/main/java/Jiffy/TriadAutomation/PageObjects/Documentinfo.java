package Jiffy.TriadAutomation.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Jiffy.TriadAutomation.AbstractComponent.AbstractComponent;

public class Documentinfo extends AbstractComponent{
	
	WebDriver driver;
	
	public Documentinfo(WebDriver driver2){
		super(driver2);
		this.driver = driver2;
		PageFactory.initElements(driver, this);
	}
	

	//Pagefactory
	
	@FindBy(xpath="//button[@id='crm3aupcn2c8nb862qn0']/descendant::div/div/div/span")
	WebElement Eyeicon;
	
	@FindBy(css="#icon-cta167h1lrral0knldf0")
	WebElement Pencilicon;
	
	@FindBy(css="#crm4os3nvtn9gpfss5bg")
	WebElement Passport;
	
	@FindBy(xpath="//input[@name='idNumber']")
	WebElement IdNumber;
	
	@FindBy(xpath="//input[@name='issueDate']")
	WebElement issueDate;
	
	@FindBy(xpath="//input[@name='expiryDate']")
	WebElement expiryDate;
	
	@FindBy(xpath="//div[text()='Issuing country']/parent::div/parent::div")
	WebElement IssuingCountry;
	
	@FindBy(xpath="//div[text()='Submit']")
	WebElement Submit;
	
	
	
	public void SelectDocument() {
		try {
			if (Eyeicon.isDisplayed() && Eyeicon.isEnabled()) {
                WaitUntilElementClickable(Eyeicon).click();
                waitUntilElementVisible(Passport).click();
        		IdNumber.clear();
        		IdNumber.sendKeys("68hjj756");
        		issueDate.sendKeys("03/04/1997");
        		expiryDate.sendKeys("03/03/2028");
        		IssuingCountry.click();
        		Submit.click();
            }
			//waitUntilElementVisible(Eyeicon).click();
		} catch(NoSuchElementException e){
			System.out.println("hellow");
//			if (Pencilicon.isDisplayed() && Pencilicon.isEnabled()) {
//                WaitUntilElementClickable(Pencilicon).click();
//            }
			//waitUntilElementVisible(Pencilicon).click();
		}
		driver.findElement(By.cssSelector("#cqbos0vr5dcg2pv29n4g")).click();//save and validate
		
	}

}
