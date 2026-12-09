package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class ChargingSiteSteps {
    private final NetworkManager network = new NetworkManager();
    private IllegalArgumentException creationError;
    private IllegalArgumentException chargePointError;

    @Given("the charging network has no charging sites")
    public void startWithEmptyNetwork() {
        assertTrue(network.getChargingSites().isEmpty());
    }

    @Given("the charging site {string} exists at {string}")
    public void givenExistingSite(String name, String address) {
        network.createChargingSite(name, address);
    }

    @When("the owner creates a charging site named {string} at {string}")
    public void createChargingSite(String name, String address) {
        try {
            network.createChargingSite(name, address);
        } catch (IllegalArgumentException exception) {
            creationError = exception;
        }
    }

    @When("the owner creates these charging sites")
    public void createChargingSites(DataTable table) {
        for (List<String> row : table.asLists(String.class)) {
            network.createChargingSite(row.get(0), row.get(1));
        }
    }

    @Then("the charging network contains {int} charging sites")
    public void verifySiteCount(int expectedCount) {
        assertEquals(expectedCount, network.getChargingSites().size());
    }

    @Then("the charging network contains a site named {string} at {string}")
    public void verifySiteWasCreated(String name, String address) {
        assertNull("Site creation should succeed", creationError);
        assertEquals(address, network.findChargingSite(name).getAddress());
    }

    @Then("the site creation is rejected because the address is required")
    public void verifyAddressWasRejected() {
        assertNotNull("Site creation should be rejected", creationError);
        assertEquals("Address is required", creationError.getMessage());
    }

    @Then("the charging network still has no charging sites")
    public void verifyNetworkIsStillEmpty() {
        assertTrue(network.getChargingSites().isEmpty());
    }

    @When("the owner adds a/an {string} charge point to {string}")
    public void addChargePoint(String mode, String siteName) {
        try {
            network.addChargePoint(siteName, ChargePoint.ChargingMode.valueOf(mode));
        } catch (IllegalArgumentException exception) {
            chargePointError = exception;
        }
    }

    @When("the owner adds {int} {string} and {int} {string} charge points to {string}")
    public void addChargePoints(
            int firstCount, String firstMode, int secondCount, String secondMode, String siteName) {
        for (int i = 0; i < firstCount; i++) {
            addChargePoint(firstMode, siteName);
        }

        for (int i = 0; i < secondCount; i++) {
            addChargePoint(secondMode, siteName);
        }
    }

    @Then("{string} has exactly {int} charge points")
    public void verifyChargePointTotal(String siteName, int expectedTotal) {
        assertNull("Adding charge points should succeed", chargePointError);
        assertEquals(expectedTotal, network.findChargingSite(siteName).getChargePoints().size());
    }

    @Then("{string} has {int} {string} and {int} {string} charge point")
    public void verifyChargingModes(
            String siteName, int firstCount, String firstMode, int secondCount, String secondMode) {
        assertEquals(firstCount, countChargePointsByMode(siteName, firstMode));
        assertEquals(secondCount, countChargePointsByMode(siteName, secondMode));
    }

    @Then("the charge point is rejected because the charging site does not exist")
    public void verifyMissingSiteWasRejected() {
        assertNotNull("Adding the charge point should be rejected", chargePointError);
        assertEquals("Charging site does not exist", chargePointError.getMessage());
    }

    private long countChargePointsByMode(String siteName, String mode) {
        ChargePoint.ChargingMode expectedMode = ChargePoint.ChargingMode.valueOf(mode);
        return network.findChargingSite(siteName).getChargePoints().stream()
                .filter(point -> point.getChargingMode() == expectedMode)
                .count();
    }
}