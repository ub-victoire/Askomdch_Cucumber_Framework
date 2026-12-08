package stepdefinitions;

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
}
