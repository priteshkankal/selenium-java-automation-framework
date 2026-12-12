package com.pritesh.automation.tests;

import com.pritesh.automation.base.BaseTest;
import com.pritesh.automation.pages.InventoryPage;
import com.pritesh.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InventoryTests extends BaseTest {

    private InventoryPage loginAsStandardUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        return new InventoryPage(driver);
    }

    @Test(description = "Verify inventory page displays six products")
    public void inventoryShouldDisplaySixProducts() {
        InventoryPage inventoryPage = loginAsStandardUser();

        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
        Assert.assertEquals(inventoryPage.getProductCount(), 6);
    }

    @Test(description = "Verify user can log out")
    public void userShouldBeAbleToLogout() {
        InventoryPage inventoryPage = loginAsStandardUser();
        inventoryPage.logout();

        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));
        Assert.assertTrue(new LoginPage(driver).isLoginButtonDisplayed());
    }
}
