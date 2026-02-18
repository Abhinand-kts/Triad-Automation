package Jiffy.TriadAutomation.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Jiffy.TriadAutomation.AbstractComponent.AbstractComponent;

public class ClientSearch extends AbstractComponent{
	WebDriver driver;
	public ClientSearch(WebDriver driver) {
		super(driver);
		this.driver =driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(id="cqbov1vr5dcg2pv29sug")
	WebElement SearchBox;
	
	@FindBy(xpath="//input[@placeholder='Search by client name']")
	WebElement Search;
	
	By UserListLocator = By.xpath("//div[@id='mappingBoxId-auto-complete']//div[contains(@class,'box')]");
	
	@FindBy(xpath="//button[@id='d4l9kpamg66ovl1di3m0']")
	WebElement OpenNewAccount;
	
	@FindBy(xpath="//div[text()='Open New Accounts']")
	WebElement OpenNewAccountText;
	
	
	public void SearchClient(String ClientName) {
		waitUntilElementVisible(SearchBox).click();
		Search.sendKeys(ClientName);
	}
	
	public void selectUser(String NameOfUser) {
		List<WebElement>users =waitUntilNoOfElementsToBeMoreThan(UserListLocator,1);
		for(WebElement user : users) {
			if (user.getText().equalsIgnoreCase("John Sebastian")){
				user.click();
				break;
			}
			
		}
	}
	
	public MultiAccountScreen ClickOpenNewAccount() {
		WaitUntilElementClickable(OpenNewAccount).click();
		waitUntilElementVisible(OpenNewAccountText);
		return new MultiAccountScreen(driver);
		
	}
	
}
