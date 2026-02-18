package Jiffy.TriadAutomation.PageObjects;

import java.util.List;
import java.util.stream.IntStream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Jiffy.TriadAutomation.AbstractComponent.AbstractComponent;

public class Employmentinfo extends AbstractComponent {

    WebDriver driver;

    public Employmentinfo(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[(text()='Employment')]/parent::div/parent::div")
    WebElement EmploymentDropdown;
    @FindBy(xpath = "//div[contains(@data-aid,'employmentInfoEmploymentStatus')]/div/div/div/div/div/div[text()='Retired']")
    WebElement EmploymentValue;
    
    @FindBy(xpath="//div[text()='Are you a director, 10% shareholder, or policy making officer of a publicly held company?']")
    WebElement AffilationText;
    
    public Affiliationinfo SelectEmploymentinfo() {
    	waitUntilElementVisible(EmploymentDropdown).click();
    	EmploymentValue.click();
    	driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
    	waitUntilElementVisible(AffilationText);
    	return new Affiliationinfo(driver);
    }
    
   

	
}
