
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import drivers.DriverManager;

public class CartPage {

    private WebDriver driver;

    public CartPage() {
        this.driver = DriverManager.getDriver();
    }

    public void open() {
        driver.get("https://askomdch.com/cart/");
    }

    public boolean containsProduct(String name) {
        String xpath = "//table[contains(@class, 'cart')]"
                + "//td[contains(@class, 'product-name')]"
                + "//a[normalize-space()='" + name + "']";

        return driver.findElements(By.xpath(xpath)).size() > 0;
    }
}
