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

public class Contactinfo extends AbstractComponent {

    WebDriver driver;

    public Contactinfo(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "input[name='primaryOwner.owner.primaryPhoneNumber']")
    WebElement PrimaryPhone;

    @FindBy(css = "input[name='primaryOwner.owner.primaryEmail']")
    WebElement Email;

    @FindBy(css = "input[placeholder='Type to find']")
    List<WebElement> address;
    
    @FindBy(xpath="//div[text()='Employment']")
    WebElement EmploymentText;

    List<String> adr = List.of(
        "2605 Kingstown",
        "676 Geary Street"
    );

    List<String> addr = List.of(
        "//div[@id='2605 Kingstown Road, Kingston, Rhode Island, 02881, United States-0-1']",
        "//div[@id='676 Geary Street, San Francisco, California, 94102, United States-0-1']"
    );

    public Employmentinfo SelectContactinfo() {
    	waitUntilElementVisible(PrimaryPhone).sendKeys("8754637897");
        Email.clear();
        Email.sendKeys("Abhi@yopmail.com");

        IntStream.range(0, address.size()).forEach(i -> {
            address.get(i).sendKeys(adr.get(i));
            driver.findElement(By.xpath(addr.get(i))).click();
        });
        driver.findElement(By.xpath("//div[contains(text(),'Save & Next')]")).click();//save and next
        waitUntilElementVisible(EmploymentText);
        return new Employmentinfo(driver);
    }
}
