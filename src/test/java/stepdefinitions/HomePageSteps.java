package stepdefinitions;

import io.cucumber.java.en.Given;

public class HomePageSteps {

    @Given ("the customer opens the AskOmDch home page")
    public void customerOpensHomePage(){
        DriverManager.getDriver().get("https://askomdch.com/");
    }
}
