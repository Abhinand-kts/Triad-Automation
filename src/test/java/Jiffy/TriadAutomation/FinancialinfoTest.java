package Jiffy.TriadAutomation;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Jiffy.TriadAutomation.Base.Base;
import Jiffy.TriadAutomation.Context.FlowContext;
import Jiffy.TriadAutomation.PageObjects.Affiliationinfo;
import Jiffy.TriadAutomation.PageObjects.ClientSearch;
import Jiffy.TriadAutomation.PageObjects.Contactinfo;
import Jiffy.TriadAutomation.PageObjects.Employmentinfo;
import Jiffy.TriadAutomation.PageObjects.Financialinfo;
import Jiffy.TriadAutomation.PageObjects.MultiAccountScreen;
import Jiffy.TriadAutomation.PageObjects.Personalinfo;

public class FinancialinfoTest extends Base {
	@Test
	public void financialinfo() {
		Financialinfo financial = FlowContext.financialinfo;
		FlowContext.suitabilityinfo=financial.SelectFinancialinfo();


			
	}

}
