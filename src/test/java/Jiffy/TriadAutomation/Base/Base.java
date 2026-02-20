package Jiffy.TriadAutomation.Base;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import org.apache.commons.io.FileUtils;


public class Base {
	
	public WebDriver driver;
	public WebDriverWait wait;
	public Properties prop;
	
	public  Properties PropertiesObject() throws IOException, FileNotFoundException {
		prop = new Properties();
		FileInputStream input = new FileInputStream(
		        System.getProperty("user.dir") +
		        "\\src\\main\\java\\Jiffy\\TriadAutomation\\Resources\\GlobalData.properties"
		    );
		prop.load(input);
		return prop;
	}
	
	public WebDriver InitialiseDriver() throws FileNotFoundException, IOException {
		PropertiesObject();
	    String browserName = prop.getProperty("Browser");

	    if (browserName.equalsIgnoreCase("Chrome")) {
	        driver = new ChromeDriver();
	    } 
	    else if (browserName.equalsIgnoreCase("FireFox")) {
	        driver = new FirefoxDriver();
	    } 
	    else if (browserName.equalsIgnoreCase("Edge")) {
	        driver = new EdgeDriver();
	    } 
	    else {
	        throw new RuntimeException("Browser not supported: " + browserName);
	    }
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    return driver;
	    
	}
	//driver initialisation
	@BeforeSuite
	public void LandOnApplication() throws FileNotFoundException, IOException{
		this.driver = InitialiseDriver();
		driver.get("https://account-onboarding.prod.triad.platform-editor.cluster.jiffy.ai/page/advisor_queue/");
	}
	
	public String TakeSS(String testName, WebDriver driver) throws IOException {

	    TakesScreenshot ts = (TakesScreenshot) driver;
	    File source = ts.getScreenshotAs(OutputType.FILE);

	    String destination = System.getProperty("user.dir") 
	            + "\\reports\\" + testName + ".png";

	    FileUtils.copyFile(source, new File(destination));

	    return destination;
	}
	
}
