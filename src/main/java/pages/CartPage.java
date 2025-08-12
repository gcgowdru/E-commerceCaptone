package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class CartPage {
    private WebDriver driver;

    // Locators from your provided list
    private By quantityLocator = By.xpath("//span[@class='bag__quantity']");
    private By removeItemLocator = By.xpath("//div[@class='shelf-item__del']");
    private By cartOpenLocator = By.cssSelector(".bag.bag--float-cart-closed");
    private By closeButtonLocator = By.xpath("//div[@class='float-cart__close-btn']");
    private By continueShoppingBTNLocator = By.xpath("//div[@class='buy-btn']");
    private By checkoutButtonLocator = By.cssSelector(".buy-btn");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Open the cart
    public void openCart() {
        driver.findElement(cartOpenLocator).click();
    }

    // Close the cart
    public void closeCart() {
        driver.findElement(closeButtonLocator).click();
    }

    // Get cart item count
    public int getCartItemCount() {
        String qtyText = driver.findElement(quantityLocator).getText().trim();
        return Integer.parseInt(qtyText);
    }

    // Check if a product is in the cart
    public boolean isProductInCart(String productName) {
        openCart();
        List<WebElement> products = driver.findElements(By.cssSelector(".shelf-item__title"));
        for (WebElement product : products) {
            if (product.getText().equalsIgnoreCase(productName)) {
                closeCart();
                return true;
            }
        }
        closeCart();
        return false;
    }

    // Remove a product from cart
    public void removeProduct(String productName) {
        openCart();
        List<WebElement> products = driver.findElements(By.cssSelector(".shelf-item"));
        for (WebElement product : products) {
            String name = product.findElement(By.cssSelector(".shelf-item__title")).getText();
            if (name.equalsIgnoreCase(productName)) {
                product.findElement(removeItemLocator).click();
                break;
            }
        }
        closeCart();
    }

    // Continue shopping button
    public void clickContinueShopping() {
        driver.findElement(continueShoppingBTNLocator).click();
    }

    // Proceed to checkout
    public void clickCheckout() {
        driver.findElement(checkoutButtonLocator).click();
    }
    
    public void proceedToCheckout() {
        driver.findElement(checkoutButtonLocator).click();
    }

    public boolean canProceedToCheckout() {
        // You can refine this based on how empty cart is detected
        return driver.findElements(checkoutButtonLocator).size() > 0 
               && driver.findElement(checkoutButtonLocator).isEnabled();
    }

}
