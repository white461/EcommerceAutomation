package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import pages.InventoryPage;
import utils.ConfigReader;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("validUsername"), ConfigReader.get("validPassword"));
        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertTrue(inventoryPage.isPageDisplayed(), "Inventory page not displayed after login");
    }

    @Test
    public void invalidLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("invalidUsername"), ConfigReader.get("validPassword"));
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message not displayed for invalid login");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"));
    }

   @Test
    public void logoutTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("validUsername"), ConfigReader.get("validPassword"));
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.logout();

        System.out.println("URL after logout click: " + driver.getCurrentUrl());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean loginButtonVisible = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("login-button"))
        ).isDisplayed();

        Assert.assertTrue(loginButtonVisible);
    }
}