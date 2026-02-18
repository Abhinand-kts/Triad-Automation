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

public class Financialinfo extends AbstractComponent {

    WebDriver driver;

    public Financialinfo(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[text()='Federal marginal tax rate']/parent::div/parent::div")
    WebElement FederalMarginalTaxrate;
    
    @FindBy(xpath = "//div[text()='12%']")
    WebElement FederalMarginalTaxrateValue;
    
    @FindBy(xpath = "//div[text()='State marginal tax rate']/parent::div/parent::div")
    WebElement StateMarginalTaxrate;
    
    @FindBy(xpath = "//div[text()='0.01 - 3%']")
    WebElement StateMarginalTaxrateValue;
    
    @FindBy(xpath = "//div[text()='Purpose Of Account']/parent::div/parent::div")
    WebElement PurposeOfAccount;
    
    @FindBy(xpath = "//div[text()='General Investing']")
    WebElement PurposeOfAccountValue;
    
    @FindBy(xpath = "//div[text()='Suitability & Risk Questionnaire']")
    WebElement SuitabilityText;

    
    public Suitabilityinfo SelectFinancialinfo() {
    	waitUntilElementVisible(FederalMarginalTaxrate).click();
    	FederalMarginalTaxrateValue.click();
    	StateMarginalTaxrate.click();
    	StateMarginalTaxrateValue.click();
    	PurposeOfAccount.click();
    	PurposeOfAccountValue.click();
    	driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
        waitUntilElementVisible(SuitabilityText);
        return new Suitabilityinfo(driver);
    }
	
}
