package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class ProductPage {
    WebDriver driver;

    By productCards = By.cssSelector(".shelf-item");
    By addToCartButton = By.cssSelector(".shelf-item__buy-btn");
    By cartCount = By.cssSelector(".bag__quantity");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    // Existing method: Add product by index
    public String addProductToCartByIndex(int index) {
        List<WebElement> products = driver.findElements(productCards);
        String productName = products.get(index).findElement(By.cssSelector(".shelf-item__title")).getText();
        products.get(index).findElement(addToCartButton).click();
        return productName;
    }

    // New method: Add product by product name
    public boolean addProductToCart(String name) {
        List<WebElement> products = driver.findElements(productCards);
        for (WebElement product : products) {
            String productName = product.findElement(By.cssSelector(".shelf-item__title")).getText().trim();
            if (productName.equalsIgnoreCase(name.trim())) {
                product.findElement(addToCartButton).click();
                return true; // Product added successfully
            }
        }
        return false; // Product not found
    }

    public int getCartItemCount() {
        String countText = driver.findElement(cartCount).getText();
        return Integer.parseInt(countText);
    }

    public CartPage goToCart() {
        driver.findElement(By.cssSelector(".bag")).click();
        return new CartPage(driver);
    }
}
