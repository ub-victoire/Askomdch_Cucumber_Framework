package stepdefinitions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.openqa.selenium.By;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageSteps {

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
        DriverManager.getDriver().findElement(By.xpath("//a[normalize-space()=' " + linkText +"']")).click();
    }

    @Then("the store page should open")
    public void storePageShouldOpen(){
        String url = DriverManager.getDriver().getCurrentUrl();

        assertTrue(url.contains("/store"), "URL was: "+ url);
    }

    @Then("the page should show {int} links with the text {string}")
    public void pageShouldShowLinks(int expectedCount, String linkText){
        String xpath = "//a[normalize-space()='"+ linkText +"']";
        int actualCount = DriverManager.getDriver().findElements(By.xpath(xpath)).size();
        assertEquals(expectedCount, actualCount, "Links found with text: " + linkText);
    }
}
