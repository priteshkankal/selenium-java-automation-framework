package com.pritesh.automation.tests;

import com.pritesh.automation.base.BaseTest;
import com.pritesh.automation.config.ConfigReader;
import com.pritesh.automation.pages.InventoryPage;
import com.pritesh.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(description = "Verify login with valid credentials")
    public void validLoginShouldOpenInventoryPage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    @Test(description = "Verify login error for an invalid password")
    public void invalidPasswordShouldShowError() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "wrong_password");

        Assert.assertTrue(loginPage.getErrorMessage()
                .contains("Username and password do not match"));
    }

    @Test(description = "Verify locked-out user cannot log in")
    public void lockedOutUserShouldShowError() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", "secret_sauce");

        Assert.assertTrue(loginPage.getErrorMessage()
                .contains("Sorry, this user has been locked out"));
    }
}
