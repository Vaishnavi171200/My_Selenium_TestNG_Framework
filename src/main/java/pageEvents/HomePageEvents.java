package pageEvents;

import pageObjects.HomePageElements;
import utils.ElementFetch;

public class HomePageEvents {

	ElementFetch ele = new ElementFetch();

	public void LoginButton()
	{
		ele.getWebElement("XPATH", HomePageElements.logInButtonText).click();

	}

}
