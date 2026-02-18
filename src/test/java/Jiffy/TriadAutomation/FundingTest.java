package Jiffy.TriadAutomation;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Jiffy.TriadAutomation.Base.Base;
import Jiffy.TriadAutomation.Context.FlowContext;
import Jiffy.TriadAutomation.PageObjects.Affiliationinfo;
import Jiffy.TriadAutomation.PageObjects.ClientSearch;
import Jiffy.TriadAutomation.PageObjects.Contactinfo;
import Jiffy.TriadAutomation.PageObjects.Employmentinfo;
import Jiffy.TriadAutomation.PageObjects.Fundinginfo;
import Jiffy.TriadAutomation.PageObjects.MultiAccountScreen;
import Jiffy.TriadAutomation.PageObjects.Personalinfo;

public class FundingTest extends Base {
	@Test
	public void funding() {
		Fundinginfo funding = FlowContext.fundinginfo;
		FlowContext.trustedinfo=funding.SelectFunding();

				
	}

}
