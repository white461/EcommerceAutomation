package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.InventoryPage;
import pages.CartPage;
import utils.ConfigReader;

public class CartTest extends BaseTest {

    // @Test
    // public void addProductToCartTest() throws Exception {
    //     LoginPage loginPage = new LoginPage(driver);
    //     loginPage.login(ConfigReader.get("validUsername"), ConfigReader.get("validPassword"));

    //     InventoryPage inventoryPage = new InventoryPage(driver);
    //     inventoryPage.addBackpackToCart();
    //     Thread.sleep(2000);

    //     Assert.assertEquals(inventoryPage.getCartCount(), 1, "Cart count should be 1 after adding a product");
    // }
 @Test
    public void addProductToCartTest() throws Exception {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("validUsername"), ConfigReader.get("validPassword"));

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        Thread.sleep(2000);

        Assert.assertEquals(inventoryPage.getCartCount(), 1, "Cart count should be 1 after adding a product");
    }

    @Test
    public void removeProductFromCartTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("validUsername"), ConfigReader.get("validPassword"));

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartCount(), 1, "Cart count should be 1 before removal");

        inventoryPage.removeBackpackFromCart();
        Assert.assertEquals(inventoryPage.getCartCount(), 0, "Cart count should be 0 after removal");
    }

    @Test
    public void cartValidationTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("validUsername"), ConfigReader.get("validPassword"));

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart should contain exactly 1 item");
        Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Backpack"), "Backpack should be in the cart");
    }
}