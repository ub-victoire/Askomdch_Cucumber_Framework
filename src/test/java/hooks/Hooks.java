package hooks;

import org.openqa.selenium.chrome.ChromeDriver;

import drivers.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;

public class Hooks {
    @BeforeAll
    public static void BeforeAllTests(){
        System.out.println("=== Test run started ===");
    }

    @Before(order = 1)
    public void beforeOrderOne() {
        System.out.println("Before hook order 1");
    }

    @Before(order = 2)
    public void beforeOrderTwo() {
        System.out.println("Before hook order 2");
    }

    @Before
    public void BeforeEachScenario(){
        System.out.println("--- Scenario starts ---");
    }

    @Before("@negative")
    public void beforeNegativeScenario(Scenario scenario) {
        System.out.println("Negative scenario: " + scenario.getName());
    }

    @BeforeStep
    public void beforeStep() {
        System.out.println(">> step starts");
    }

    @Before("@ui")
    public void openBrowser(){
        DriverManager.setDriver((new ChromeDriver()));
    }

    @After("@ui")
    public void closeBrowser(){
        if(DriverManager.getDriver() != null){
            DriverManager.getDriver().quit();
            DriverManager.setDriver(null);
        }
    }

    @After
    public void afterEachScenario(){
        System.out.println("--- Scenario ends ---");
    }

    @After(order = 1)
    public void afterResult(Scenario scenario) {
        System.out.println("Result: " + (scenario.isFailed() ? "failed" : "passed"));
    }

    @AfterAll
    public static void afterAllTests(){
        System.out.println("=== Test run finished ===");
    }
}
