package Jiffy.TriadAutomation;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.Test;

import Jiffy.TriadAutomation.Base.Base;
import Jiffy.TriadAutomation.Context.FlowContext;
import Jiffy.TriadAutomation.PageObjects.LoginPage;

public class LoginPageTest extends Base{

	@Test
	public void LoginToApp() throws FileNotFoundException, IOException{
		PropertiesObject();
		String UserName= prop.getProperty("UserName");
		String Password= prop.getProperty("Password");
		LoginPage loginpage = new LoginPage(driver);
		FlowContext.searchclientpage = loginpage.loginApplication(UserName, Password);
	}

}

