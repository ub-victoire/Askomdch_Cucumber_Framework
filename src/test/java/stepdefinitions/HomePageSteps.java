package stepdefinitions;

import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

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
}
