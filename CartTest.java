package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {

    @Test
    public void addItemToCartTest() {
        // Step 1 - Login first
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Step 2 - Add item to cart
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        // Step 3 - Verify cart badge shows 1
        String cartCount = productsPage.getCartCount();
        Assert.assertEquals(cartCount, "1", "Cart count should be 1 after adding one item");
    }
}
