package stepdefinitions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageSteps {

    private By linkWithText(String text){
        return By.xpath("//a[normalize-space()='" + text +"']");
    }

    @Given ("the customer opens the AskOmDch home page")
    public void customerOpensHomePage(){
        DriverManager.getDriver().get("https://askomdch.com/");
    }

    @Then("the page title should contain {string}")
    public void pageTitleShouldContain(String expectedText){
        String title = DriverManager.getDriver().getTitle();
        assertTrue(title.contains(expectedText), "Title was: " + title);
    }

    @When("the customer clicks {string}")
    public void customerClicks(String linkText){
        DriverManager.getDriver().findElement(By.xpath("//a[normalize-space()='"+ linkText +"']")).click();
    }

    @Then("the store page should open")
    public void storePageShouldOpen(){
        String url = DriverManager.getDriver().getCurrentUrl();

        assertTrue(url.contains("/store"), "URL was: "+ url);
    }

    @Then("the page should show {int} links with the text {string}")
    public void pageShouldShowLinks(int expectedCount, String linkText){
        String xpath = "//a[normalize-space()='"+linkText+"']";
        int actualCount = DriverManager.getDriver().findElements(By.xpath(xpath)).size();
        assertEquals(expectedCount, actualCount, "Links found with text: " + linkText);
    }


    @When("the customer adds {string} from the home page")
    public void customerAddsFromHomePage(String productName) {
        String xpath = "//li[contains(., '" + productName + "')]//a[normalize-space()='Add to cart']";
        DriverManager.getDriver().findElement(By.xpath(xpath)).click();

        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("a.added_to_cart")));
    }

    @When("the customer opens the cart")
    public void customerOpensCart() {
        DriverManager.getDriver().get("https://askomdch.com/cart/");
    }

    @Then("the cart page should show {string}")
    public void cartPageShouldShow(String productName) {
        String xpath = "//table[contains(@class, 'cart')]//td[contains(@class, 'product-name')]//a[normalize-space()='" + productName + "']";
        int count = DriverManager.getDriver().findElements(By.xpath(xpath)).size();
        assertTrue(count > 0, "Product not found in cart: " + productName);
    }

}
