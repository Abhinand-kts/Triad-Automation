package Jiffy.TriadAutomation.AbstractComponent;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponent {
	WebDriver driver;
	WebDriverWait wait;
	
	public AbstractComponent(WebDriver driver) {
		this.driver=driver;
		this.wait =new WebDriverWait(driver, Duration.ofSeconds(25));
	}

	public List<WebElement> waitUntilNoOfElementsToBeMoreThan(By Locator,Integer MinNoOfElements) {
		List<WebElement> users= wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(Locator, MinNoOfElements));
		return users;
	}
	//wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//button[@id='d4l9kpamg66ovl1di3m0']")))).click();//open new acnt btn
	public  WebElement waitUntilElementVisible(WebElement element) {
		WebElement element1 =wait.until(ExpectedConditions.visibilityOf(element));
		return element1;
	}
	public  List<WebElement> waitUntilAllElementsVisible(List<WebElement> elements) {
		List<WebElement> lwe =wait.until(ExpectedConditions.visibilityOfAllElements(elements));
		return lwe;
	}
	public WebElement WaitUntilElementClickable(WebElement ClickElement) {
		WebElement click = wait.until(ExpectedConditions.elementToBeClickable(ClickElement));
		return click;
	}

}
