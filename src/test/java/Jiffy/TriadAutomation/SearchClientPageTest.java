package Jiffy.TriadAutomation;

import org.testng.annotations.Test;

import Jiffy.TriadAutomation.Base.Base;
import Jiffy.TriadAutomation.Context.FlowContext;
import Jiffy.TriadAutomation.PageObjects.ClientSearch;

public class SearchClientPageTest extends Base {
	@Test
	public void SearchClient() {
		String NameOfUser ="John Sebastian";
		ClientSearch search = FlowContext.searchclientpage;
		search.SearchClient(NameOfUser);
		search.selectUser(NameOfUser);//Provide the name of the user needs to be selected
		FlowContext.MultiAccountScreen= search.ClickOpenNewAccount();//Click on Open new Account Button
	}

}
