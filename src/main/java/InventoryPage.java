
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;


public class InventoryPage {
     WebDriver driver;

     By menuButtonLocator = By.id("react-burger-menu-btn");
     By allItemsLinkLocator = By.id("inventory_sidebar_link");
     By aboutLinkLocator = By.id("about_sidebar_link");
     By logoutLinkLocator = By.id("logout_sidebar_link");
     By resetLinkLocator = By.id("reset_sidebar_link");

     By sortDropdownLocator = By.className("product_sort_container");
     By itemNameLocator = By.className("inventory_item_name");
     By itemPriceLocator = By.className("inventory_item_price");
     By addToCartBackpackLocator = By.id("add-to-cart-sauce-labs-backpack");
     By cartBadgeLocator = By.className("shopping_cart_badge");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public void waitForInventoryPageToLoad() {

        WaitUtils.waitForElementVisible(driver, sortDropdownLocator, 10);

        WaitUtils.waitForElementVisible(driver, addToCartBackpackLocator, 10);
    }

    public void openMenu() {

        WaitUtils.waitForElementClickable(driver, menuButtonLocator, 40).click();}


    public void clickReset() {WaitUtils.waitForElementClickable(driver, resetLinkLocator, 10).click();}

    public void clickAllItems() {
        WaitUtils.waitForElementVisible(driver, allItemsLinkLocator, 10).click();}

    public void clickAbout() {
        WaitUtils.waitForElementVisible(driver, aboutLinkLocator, 10).click();}

    public void clickLogout() {
        WaitUtils.waitForElementVisible(driver, logoutLinkLocator, 10).click();}


    public void selectFilter(String value) {
        WebElement dropdownElement = WaitUtils.waitForElementClickable(driver, sortDropdownLocator, 10);
        Select dropdown = new Select(dropdownElement);
        dropdown.selectByValue(value);}

    public List<String> getItemNames() {
        List<WebElement> elements = driver.findElements(itemNameLocator);
        List<String> names = new ArrayList<>();
        for (WebElement element : elements) {
            names.add(element.getText());
        }
        return names;
    }

    public List<Double> getItemPrices() {
        List<WebElement> elements = driver.findElements(itemPriceLocator);
        List<Double> prices = new ArrayList<>();
        for (WebElement element : elements) {
            prices.add(Double.parseDouble(element.getText().replace("$", "")));
        }
        return prices;
    }

    public void addBackpackToCart() {

        WaitUtils.waitForElementClickable(driver, addToCartBackpackLocator, 10).click();}

    public String getCartBadgeText() {
        try {
            return driver.findElement(cartBadgeLocator).getText();
        } catch (Exception e) {
            return "0";
        }
    }
    public boolean isCartBadgeDisplayed() {
        try {
            return driver.findElement(cartBadgeLocator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public boolean isCartEmpty() {
        return driver.findElements(cartBadgeLocator).isEmpty();
    }
    public void refreshPage() {
        driver.navigate().refresh();
    }
}