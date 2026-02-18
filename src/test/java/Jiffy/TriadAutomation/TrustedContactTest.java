package Jiffy.TriadAutomation;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Jiffy.TriadAutomation.Base.Base;
import Jiffy.TriadAutomation.Context.FlowContext;
import Jiffy.TriadAutomation.PageObjects.Affiliationinfo;
import Jiffy.TriadAutomation.PageObjects.ClientSearch;
import Jiffy.TriadAutomation.PageObjects.Contactinfo;
import Jiffy.TriadAutomation.PageObjects.Employmentinfo;
import Jiffy.TriadAutomation.PageObjects.MultiAccountScreen;
import Jiffy.TriadAutomation.PageObjects.Personalinfo;
import Jiffy.TriadAutomation.PageObjects.Trustedinfo;

public class TrustedContactTest extends Base {
	@Test
	public void trustedContact() {
		Trustedinfo trust = FlowContext.trustedinfo;
		FlowContext.feesinfo=trust.SelectTrust();

				
	}

}
