package Jiffy.TriadAutomation;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.Test;

import Jiffy.TriadAutomation.Base.Base;
import Jiffy.TriadAutomation.Context.FlowContext;
import Jiffy.TriadAutomation.PageObjects.ClientSearch;
import Jiffy.TriadAutomation.PageObjects.MultiAccountScreen;

public class MultiAccountPageTest extends Base {
	@Test
	public void MultiAccount() throws FileNotFoundException, IOException {
		PropertiesObject();
		String registrationType = prop.getProperty("registrationType");
		String PrimaryOwner = prop.getProperty("PrimaryOwner");
		MultiAccountScreen multiAccount = FlowContext.MultiAccountScreen;
		multiAccount.SelectDropdownValue(registrationType, PrimaryOwner);
		FlowContext.personalinfo=multiAccount.ClickProceed();//click on Proceed Button
	}

}
