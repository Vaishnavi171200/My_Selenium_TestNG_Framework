package qa.tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.LoginPageEvents;
import utils.ElementFetch;

public class Testcase01 extends BaseTest {
  ElementFetch ele = new ElementFetch();
  HomePageEvents homePage = new HomePageEvents();
  LoginPageEvents loginPage = new   LoginPageEvents();
  @Test
  public void sampleMethodforEnteringCredentials()
  {
	  homePage.LoginButton();
	  loginPage.verifyIfLoginPageIsLoaded();
	  loginPage.enterCredentials();
  }
}
