package io.cucumber.glue;


import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class Home extends Context {
	
  io.cucumber.pages.Home home;
  public Home(Manager manager) {
    super(manager);
	this.home = new io.cucumber.pages.Home(manager.getDriver());
  }

  @When("A Href Links are extracted")
  public void a_href_links_are_extracted() {
	    this.home.extractLinks();
  }
  @Then("A Href Links are validated")
  public void a_href_links_are_validated() {
		
		List<WebElement> links = this.home.extractLinks();
		boolean allLinksPresent = this.home.validateLinks(links);
		Assertions.assertTrue(allLinksPresent, "result(s) are not present in the expected list of strings");

 }

  @Given("the 'Basic Auth' example is clicked")
  public void clickBasicAuth() {
		this.home.clickBasicAuth();
   }

    @When("the Sortable Data Table is Clicked")
    public void the_Sortable_Data_Table_is_Clicked() {
        this.home.clickSortedTableData();
    }



		
}
