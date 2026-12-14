package io.cucumber.glue;

import java.io.IOException;
import java.util.LinkedList;

import org.junit.jupiter.api.Assertions;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Tables extends Context {

    private final io.cucumber.pages.Tables tables;
    public LinkedList<LinkedList<String>> tableDataExtractedFromWebsite;
    public Tables(Manager manager) {
        super(manager);
        this.tables = new io.cucumber.pages.Tables(manager.getDriver());
        
    }

    @When("Extract the Table Data")
    public void extractTableData() {
        tableDataExtractedFromWebsite = this.tables.extractTableData();
    }

    @Then("Validate the Table Data")
    public void validateTableData() throws IOException {
        boolean isTableDataValid = tables.validateTableData(tableDataExtractedFromWebsite);
        Assertions.assertTrue(isTableDataValid, "The table data extracted from the website does not match the expected data.");
    }
 
}
