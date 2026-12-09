package org.example;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class CustomerSteps {
    private final UserManager users = new UserManager();
    private IllegalArgumentException registrationError;
    private boolean loggedIn;

    @Given("no customers are registered")
    public void verifyEmptyAccounts() {
        assertTrue(users.getCustomers().isEmpty());
    }

    @Given("a customer named {string} is registered as {string} with password {string}")
    public void registerExistingCustomer(String name, String email, String password) {
        users.registerCustomer(name, email, password);
    }

    @When("{string} registers with email {string} and password {string}")
    public void registerCustomer(String name, String email, String password) {
        try {
            users.registerCustomer(name, email, password);
        } catch (IllegalArgumentException exception) {
            registrationError = exception;
        }
    }

    @When("these customers register")
    public void registerCustomers(DataTable table) {
        for (List<String> row : table.asLists(String.class)) {
            users.registerCustomer(row.get(0), row.get(1), row.get(2));
        }
    }

    @Then("{int} customers are registered")
    public void verifyCustomerCount(int expectedCount) {
        assertEquals(expectedCount, users.getCustomers().size());
    }

    @Then("registration succeeds")
    public void verifyRegistrationSucceeded() {
        assertNull(registrationError);
    }

    @Then("the only registered customer is {string} with email {string}")
    public void verifyCustomer(String name, String email) {
        assertEquals(1, users.getCustomers().size());
        Customer customer = users.getCustomers().get(0);
        assertEquals(name, customer.getName());
        assertEquals(email, customer.getEmail());
    }

    @Then("registration is rejected with {string}")
    public void verifyRegistrationWasRejected(String message) {
        assertNotNull(registrationError);
        assertEquals(message, registrationError.getMessage());
    }

    @When("the customer logs in with email {string} and password {string}")
    public void logIn(String email, String password) {
        loggedIn = users.login(email, password);
    }

    @Then("access to the customer account is granted")
    public void verifyAccessGranted() {
        assertTrue(loggedIn);
    }

    @Then("access to the customer account is denied")
    public void verifyAccessDenied() {
        assertFalse(loggedIn);
    }
}