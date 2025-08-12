package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    private WebDriver driver;

    // Locators
    private By firstNameLocator = By.id("firstNameInput");
    private By lastNameLocator = By.id("lastNameInput");
    private By addressLocator = By.id("addressLine1Input");
    private By provinceLocator = By.id("provinceInput");
    private By postCodeLocator = By.id("postCodeInput");
    private By submitBtnLocator = By.id("checkout-shipping-continue");
    private By successMsgLocator = By.xpath("//h1[contains(text(),'Thank you for your order')]");
    private By emptyCartMsgLocator = By.xpath("//div[contains(text(),'Your cart is empty')]");

    // Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void enterFirstName(String firstName) {
        driver.findElement(firstNameLocator).clear();
        driver.findElement(firstNameLocator).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(lastNameLocator).clear();
        driver.findElement(lastNameLocator).sendKeys(lastName);
    }

    public void enterAddress(String address) {
        driver.findElement(addressLocator).clear();
        driver.findElement(addressLocator).sendKeys(address);
    }

    public void enterProvince(String province) {
        driver.findElement(provinceLocator).clear();
        driver.findElement(provinceLocator).sendKeys(province);
    }

    public void enterPostCode(String postCode) {
        driver.findElement(postCodeLocator).clear();
        driver.findElement(postCodeLocator).sendKeys(postCode);
    }

    public void clickContinue() {
        driver.findElement(submitBtnLocator).click();
    }

    public boolean isOrderSuccessful() {
        return driver.findElements(successMsgLocator).size() > 0;
    }

    public boolean isCartEmptyMessageDisplayed() {
        return driver.findElements(emptyCartMsgLocator).size() > 0;
    }

    // ===== Methods your tests expect =====

    // Fills shipping details in one go
    public void fillShippingDetails(String firstName, String lastName, String address, String province, String postCode, String countryIgnored) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterAddress(address);
        enterProvince(province);
        enterPostCode(postCode);
        // countryIgnored is unused because bstackdemo.com has no country field
    }

    // Clicks the place order / continue button
    public void placeOrder() {
        clickContinue();
    }

    // Checks if order confirmation message is displayed
    public boolean isOrderConfirmed() {
        return isOrderSuccessful();
    }
}
