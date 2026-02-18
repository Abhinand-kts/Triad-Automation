package Jiffy.TriadAutomation.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import Jiffy.TriadAutomation.AbstractComponent.AbstractComponent;

import java.time.Duration;

public class LoginPage extends AbstractComponent{
	
	WebDriver driver;
	WebDriverWait wait;
	
	public LoginPage(WebDriver driver2){
		super(driver2);
		this.driver = driver2;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		PageFactory.initElements(driver, this);
	}
	

	//Pagefactory
	
	@FindBy(id="username")
	WebElement UserName;
	
	@FindBy(id="password")
	WebElement Password;
	
	@FindBy(id="kc-login")
	WebElement LoginBtn;
	
	@FindBy(xpath="//div[text()='My Tasks']")
	WebElement AdvisorQueueText;
	
	
	public ClientSearch loginApplication(String username, String pass) {
		waitUntilElementVisible(UserName).sendKeys(username);
		Password.sendKeys(pass);
		LoginBtn.click();
		waitUntilElementVisible(AdvisorQueueText);
		return new ClientSearch(driver);
	}
	

}
