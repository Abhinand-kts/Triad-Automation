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

public class Affiliationinfo extends AbstractComponent {

    WebDriver driver;

    public Affiliationinfo(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@name='No']")
    List<WebElement> AffiliationRadio;
    
    @FindBy(xpath = "//div[text()='Federal marginal tax rate']")
    WebElement FinancialText;
    
    

    

    public Financialinfo SelectAffilationinfo() {
        for (WebElement radio : AffiliationRadio) {
            if (radio.isDisplayed() && radio.isEnabled()) {
                WaitUntilElementClickable(radio).click();
            }
        }
        driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
        waitUntilElementVisible(FinancialText);
        return new Financialinfo(driver);
    }

	
}
