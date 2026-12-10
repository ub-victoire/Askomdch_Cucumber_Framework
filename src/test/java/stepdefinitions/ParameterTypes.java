package stepdefinitions;

import domain.Availability;
import io.cucumber.java.ParameterType;

public class ParameterTypes {
    @ParameterType("available in stock| out of stock")
    public Availability availability(String text){
        return text.equals("available in stock")
            ? Availability.IN_STROCK
            : Availability.OUT_OF_STOCK;
    }
}
