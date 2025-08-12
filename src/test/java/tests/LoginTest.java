package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("demouser");
        loginPage.enterPassword("testingisfun99");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isLogoutButtonVisible(), "Logout button should be displayed after successful login.");
    }

    @Test(priority = 2)
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("invalidUser");
        loginPage.enterPassword("wrongPass");
        loginPage.clickLogin();

        String expectedMsg = "Invalid Username";
        Assert.assertEquals(loginPage.getErrorMessage(), expectedMsg, "Error message should match expected text.");
    }
}
