package pageEvents;

import org.testng.Assert;

import pageObjects.LoginPageElements;
import utils.ElementFetch;

public class LoginPageEvents {

    ElementFetch ele = new ElementFetch();

    public void verifyIfLoginPageIsLoaded() {
        Assert.assertTrue(
            ele.getWebElements("XPATH", LoginPageElements.loginText).size() > 0,
            "Login page element not found"
        );
    }

    public void enterCredentials() {
        ele.getWebElement("XPATH", LoginPageElements.emailAddress)
           .sendKeys("vaishnavi.seshadri24@gmail.com");

        ele.getWebElement("XPATH", LoginPageElements.passwordField)
           .sendKeys("Vaish@123");
    }
}
