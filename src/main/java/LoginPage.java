import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    By usernameLocator = By.id("user-name");
    By passwordLocator = By.id("password");
    By loginButtonLocator = By.id("login-button");
    By errorLocator = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String username, String password) {
        WaitUtils.waitForElementVisible(driver, usernameLocator, 5).sendKeys(username);
        driver.findElement(passwordLocator).sendKeys(password);
        WaitUtils.waitForElementClickable(driver, loginButtonLocator, 5).click();
    }
    public boolean isLoginButtonVisible() {
        try {
            return WaitUtils.waitForElementVisible(driver, loginButtonLocator, 5).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}