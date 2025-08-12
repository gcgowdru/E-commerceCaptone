package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private Keys commandKey;

    @FindBy(id = "react-select-2-input") private WebElement userName;
    @FindBy(id = "react-select-3-input") private WebElement passWord;
    @FindBy(id = "login-btn") private WebElement loginButton;
    @FindBy(xpath = "//h3[@class='api-error']") private WebElement validationMessage;
    @FindBy(id = "signin") private WebElement logoutButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.commandKey = System.getProperty("os.name").toLowerCase().contains("mac") ? Keys.COMMAND : Keys.CONTROL;
        PageFactory.initElements(driver, this);
    }

    private void clearAndType(WebElement element, String text) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        new Actions(driver)
                .moveToElement(element)
                .click()
                .keyDown(commandKey)
                .sendKeys("a")
                .keyUp(commandKey)
                .sendKeys(Keys.DELETE)
                .sendKeys(text)
                .sendKeys(Keys.ENTER) // For react-select
                .perform();
    }

    public void enterUsername(String username) {
        clearAndType(userName, username);
    }

    public void enterPassword(String password) {
        clearAndType(passWord, password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        try {
            loginButton.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", loginButton);
            wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        }
    }

    public boolean isLogoutButtonVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(logoutButton)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(validationMessage)).getText();
        } catch (TimeoutException e) {
            return "";
        }
    }

    // New reusable method for full login flow
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
