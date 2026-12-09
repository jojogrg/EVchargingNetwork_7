package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

public class ChargePointStateSteps {
    private final NetworkManager network = new NetworkManager();
    private IllegalArgumentException stateChangeError;

    @Given("the site {string} has one available charge point")
    public void createSiteWithAvailablePoint(String siteName) {
        network.createChargingSite(siteName, "Handelskai 100, Vienna");
        ChargePoint point = network.addChargePoint(siteName, ChargePoint.ChargingMode.AC);
        assertEquals(ChargePoint.OperationalState.AVAILABLE, point.getOperationalState());
    }

    @When("the owner sets charge point {int} at {string} to {string}")
    public void setChargePointState(int pointNumber, String siteName, String state) {
        ChargePoint.OperationalState newState = ChargePoint.OperationalState.valueOf(state);
        try {
            network.setChargePointState(siteName, pointNumber, newState);
        } catch (IllegalArgumentException exception) {
            stateChangeError = exception;
        }
    }

    @Then("charge point {int} at {string} has state {string}")
    public void verifyChargePointState(int pointNumber, String siteName, String state) {
        assertNull("The state change should succeed", stateChangeError);
        verifyChargePointStateWasUnchanged(pointNumber, siteName, state);
    }

    @Then("the state change is rejected because the charge point does not exist")
    public void verifyMissingChargePointWasRejected() {
        assertNotNull("The state change should be rejected", stateChangeError);
        assertEquals("Charge point does not exist", stateChangeError.getMessage());
    }

    @Then("charge point {int} at {string} remains {string}")
    public void verifyChargePointStateWasUnchanged(int pointNumber, String siteName, String state) {
        assertEquals(ChargePoint.OperationalState.valueOf(state),
                network.findChargePoint(siteName, pointNumber).getOperationalState());
    }
}