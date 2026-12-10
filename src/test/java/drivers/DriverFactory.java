
package drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import utils.ConfigReader;

public class DriverFactory {

    public static WebDriver createDriver() {

        Browser browser = Browser.from(ConfigReader.get("browser"));

        boolean headless = Boolean.parseBoolean(
                ConfigReader.get("headless"));

        switch (browser) {

            case CHROME:
                ChromeOptions chromeOptions = new ChromeOptions();

                if (headless) {
                    chromeOptions.addArguments("--headless=new");
                }

                chromeOptions.addArguments("--window-size=1920,1080");

                return new ChromeDriver(chromeOptions);

            case FIREFOX:
                FirefoxOptions firefoxOptions = new FirefoxOptions();

                if (headless) {
                    firefoxOptions.addArguments("-headless");
                }

                return new FirefoxDriver(firefoxOptions);
        }

        throw new IllegalStateException("Unexpected browser: " + browser);
    }
}
