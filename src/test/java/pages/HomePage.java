
package pages;

import java.time.Duration;

import utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import drivers.DriverManager;

public class HomePage {

    private WebDriver driver;

    public HomePage() {
        this.driver = DriverManager.getDriver();
    }

    public void open() {
        driver.get(ConfigReader.get("baseUrl"));
    }

    public String getTitle() {
        return driver.getTitle();
    }

    private By linkWithText(String text) {
        return By.xpath("//a[normalize-space()='" + text + "']");
    }

    public void clickLink(String linkText) {
        driver.findElement(linkWithText(linkText)).click();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public int countLinks(String linkText) {
        return driver.findElements(linkWithText(linkText)).size();
    }

    public void addToCart(String productName) {
        String xpath = "//li[contains(., '" + productName
                + "')]//a[normalize-space()='Add to cart']";

        driver.findElement(By.xpath(xpath)).click();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("a.added_to_cart")));
    }
}
