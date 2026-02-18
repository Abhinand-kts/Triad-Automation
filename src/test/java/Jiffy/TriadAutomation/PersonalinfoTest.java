package Jiffy.TriadAutomation;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Jiffy.TriadAutomation.Base.Base;
import Jiffy.TriadAutomation.Context.FlowContext;
import Jiffy.TriadAutomation.PageObjects.ClientSearch;
import Jiffy.TriadAutomation.PageObjects.MultiAccountScreen;
import Jiffy.TriadAutomation.PageObjects.Personalinfo;

public class PersonalinfoTest extends Base {
	@Test
	public void Personalinfo() {
		Personalinfo personal = FlowContext.personalinfo;
		FlowContext.contactinfo=personal.SelectPersonalDetails();
	}

}
