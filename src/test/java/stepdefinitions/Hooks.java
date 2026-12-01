package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;

public class Hooks {
    @BeforeAll
    public static void BeforeAllTests(){
        System.out.println("=== Test run started ===");
    }

    @Before
    public void BeforeEachScenario(){
        System.out.println("--- Scenario starts ---");
    }

    @After
    public void afterEachScenario(){
        System.out.println("--- Scenario ends");
    }

    @AfterAll
    public static void afterAllTests(){
        System.out.println("=== Test run finished ===");
    }
}
