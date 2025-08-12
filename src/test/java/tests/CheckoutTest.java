
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;
import pages.CheckoutPage;

public class CheckoutTest extends BaseTest {

    @Test(priority = 1, description = "TC_007: Place order with valid details")
    public void placeOrderWithValidDetails() {
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // Login
        loginPage.login("demouser", "testingisfun99");

        // Add product to cart
        productPage.addProductToCart("iPhone 12");

        // Open cart and proceed to checkout
        cartPage.openCart();
        Assert.assertTrue(cartPage.isProductInCart("iPhone 12"), "Product should be in cart");
        cartPage.proceedToCheckout();

        // Fill in checkout details
        checkoutPage.fillShippingDetails(
                "John Doe",
                "123 Main St",
                "New York",
                "NY",
                "10001",
                "United States"
        );
        checkoutPage.placeOrder();

        // Verify order confirmation
        Assert.assertTrue(checkoutPage.isOrderConfirmed(), "Order confirmation should be displayed");
    }

    @Test(priority = 2, description = "TC_008: Checkout flow without adding items (negative test)")
    public void checkoutWithoutAddingItems() {
        LoginPage loginPage = new LoginPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Login
        loginPage.login("demouser", "testingisfun99");

        // Open cart without adding products
        cartPage.openCart();

        // Try proceeding to checkout
        boolean canProceed = cartPage.canProceedToCheckout();

        // Expect failure
        Assert.assertFalse(canProceed, "Checkout should not be allowed with empty cart");
    }
}
