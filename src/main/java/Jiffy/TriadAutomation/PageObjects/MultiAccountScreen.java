package Jiffy.TriadAutomation.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import Jiffy.TriadAutomation.PageObjects.*;
import Jiffy.TriadAutomation.AbstractComponent.AbstractComponent;

public class MultiAccountScreen extends AbstractComponent{
	WebDriver driver;
	public MultiAccountScreen(WebDriver driver) {
		super(driver);
		this.driver =driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[contains(text(),'Wealth')]")
	WebElement ProductType;
	
	@FindBy(xpath="//div[contains(@class,'fullWidthContainer-0-1-88')]/div[contains(text(),'Schwab')]")
	WebElement Custodian;
	
	@FindBy(xpath="//div[contains(@class,'fullWidthContainer-0-1-88')]/div[contains(text(),'Brokerage')]")
	WebElement AccountManagementType;
	
	@FindBy(xpath="//button[@id='d20sb07q2r8ovk0kj5dg']")
	WebElement ProceedBtn;
	
	@FindBy(xpath="//div[text()='First name']")
	WebElement FirstNameText;
	
	//proceed
	
	By DropdownLocator = By.xpath("//div[@id='listView']/div/div/div/div/div[contains(@class,\"textLabel\")]");

	public  List<WebElement> GetDropdownList() {
		List<WebElement> multidropdown =waitUntilNoOfElementsToBeMoreThan(DropdownLocator,5);
		return multidropdown;
		
	}
	
	public void SelectDropdownValue(String registrationType, String PrimaryOwner) {
		List<WebElement> multidropdown = GetDropdownList();// To get the list of dropdown elements in Multi Account Screen
		
		for(int i=0;i<multidropdown.size();i++) {
			if(i==1) {
				multidropdown.get(i).click();
				ProductType.click();
			}
			else if(i==2) {
				multidropdown.get(i).click();
				driver.findElement(By.xpath("//div[contains(@class,'fullWidthContainer')]/div[text()='"+registrationType+"']")).click();
			}
			else if(i==3) {
				multidropdown.get(i).click();
				driver.findElement(By.xpath("//div[contains(@class,'fullWidthContainer-0-1-88')]/div[contains(text(),'"+PrimaryOwner+"')]")).click();
			}
			else if(i==4) {
				multidropdown.get(i).click();
				Custodian.click();
			}
			else if(i==5) {
				multidropdown.get(i).click();
				AccountManagementType.click();
			}
		}

	}
	public Personalinfo ClickProceed(){
		ProceedBtn.click();
		waitUntilElementVisible(FirstNameText);
		return new Personalinfo(driver);
	}
	
	
	
}
