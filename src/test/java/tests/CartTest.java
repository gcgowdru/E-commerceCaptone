package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;

public class CartTest extends BaseTest {

    @Test(priority = 1)
    public void TC_004_addSingleItemToCart() {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("demouser", "testingisfun99");

        // Add first product to cart
        ProductPage productPage = new ProductPage(driver);
        String productName = productPage.addProductToCartByIndex(0);

        // Go to cart and verify
        CartPage cartPage = productPage.goToCart();
        Assert.assertTrue(cartPage.isProductInCart(productName), 
            "Product should be in cart after adding");
    }

    @Test(priority = 2)
    public void TC_005_addMultipleItemsAndVerifyCartCount() {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("demouser", "testingisfun99");

        // Add first two products
        ProductPage productPage = new ProductPage(driver);
        productPage.addProductToCartByIndex(0);
        productPage.addProductToCartByIndex(1);

        // Verify cart count
        int cartCount = productPage.getCartItemCount();
        Assert.assertEquals(cartCount, 2, "Cart count should match number of added items");
    }

    @Test(priority = 3)
    public void TC_006_removeItemFromCart() {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("demouser", "testingisfun99");

        // Add product to cart
        ProductPage productPage = new ProductPage(driver);
        String productName = productPage.addProductToCartByIndex(0);

        // Go to cart
        CartPage cartPage = productPage.goToCart();

        // Remove the product
        cartPage.removeProduct(productName);

        // Verify product not in cart
        Assert.assertFalse(cartPage.isProductInCart(productName),
            "Product should be removed from cart");
    }
}
