package Jiffy.TriadAutomation;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Jiffy.TriadAutomation.Base.Base;
import Jiffy.TriadAutomation.Context.FlowContext;
import Jiffy.TriadAutomation.PageObjects.ClientSearch;
import Jiffy.TriadAutomation.PageObjects.Contactinfo;
import Jiffy.TriadAutomation.PageObjects.MultiAccountScreen;
import Jiffy.TriadAutomation.PageObjects.Personalinfo;

public class ContactinfoTest extends Base {
	@Test
	public void contactinfo() {
		Contactinfo contact = FlowContext.contactinfo;
		FlowContext.employmentinfo=contact.SelectContactinfo();
		//Thread.sleep(2000);
		
	}

}
