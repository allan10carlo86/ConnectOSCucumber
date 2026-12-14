package io.cucumber.glue;

import org.junit.jupiter.api.Assertions;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BasicAuth extends Context {

    private final io.cucumber.pages.BasicAuth basicAuth;

    public BasicAuth(Manager manager) {
        super(manager);
        this.basicAuth = new io.cucumber.pages.BasicAuth(manager.getDriver());
    }


    @When("^Valid credentials of username '(.+)' and password '(.+)' are supplied$")
    public void valid_credentials_of_username_and_password_are_supplied(String username, String password)
            throws InterruptedException {
        basicAuth.enterCredentials(username, password);
    }

    @Then("Basic Auth Home Page should be displayed")
    public void basic_auth_home_page_should_be_displayed() {
        Assertions.assertTrue(basicAuth.isPageLoaded(), "Basic Auth Home Page is not displayed");
    }
}