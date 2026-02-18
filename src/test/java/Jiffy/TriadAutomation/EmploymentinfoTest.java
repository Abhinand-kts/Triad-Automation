package Jiffy.TriadAutomation;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Jiffy.TriadAutomation.Base.Base;
import Jiffy.TriadAutomation.Context.FlowContext;
import Jiffy.TriadAutomation.PageObjects.ClientSearch;
import Jiffy.TriadAutomation.PageObjects.Contactinfo;
import Jiffy.TriadAutomation.PageObjects.Employmentinfo;
import Jiffy.TriadAutomation.PageObjects.MultiAccountScreen;
import Jiffy.TriadAutomation.PageObjects.Personalinfo;

public class EmploymentinfoTest extends Base {
	@Test
	public void employmentinfo() {
		Employmentinfo employment = FlowContext.employmentinfo;
		FlowContext.affiliationinfo=employment.SelectEmploymentinfo();
	
		
	}

}
