package io.cucumber.pages;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class Home extends Page {

  By byLinks = By.xpath("//li[contains(@title, \" - \")]");
  By byBasicAuthLink = By.xpath("//a[contains(text(), 'Basic Auth')]");
  By bySortableDataTableLink = By.xpath("//a[@href=\"/tables\"]");
  Iterator<WebElement> WebElementLinksIterator = null;
  List<WebElement> WebElementLinks = null;
  List<String> listOfStrings =  new LinkedList<>();;

  public Home(ChromeDriver driver) {
    super(driver);
  }

  public List<WebElement> extractLinks() {
	    this.WebElementLinks = super.driver.findElements(byLinks);
      return this.WebElementLinks;
  }

  public void clickBasicAuth() {
    WebElement basicAuthLink = super.driver.findElement(byBasicAuthLink);
    basicAuthLink.click();
  }

  public boolean validateLinks(List<WebElement> expectedListOfStrings) {
 
	    this.listOfStrings.add("A/B Testing");
	    this.listOfStrings.add("Add/Remove Elements");
	    this.listOfStrings.add("Basic Auth (user and pass: admin)");
	    this.listOfStrings.add("Broken Images");
	    this.listOfStrings.add("Challenging DOM");
	    this.listOfStrings.add("Context Menu");
	    this.listOfStrings.add("Digest Authentication (user and pass: admin)");
	    this.listOfStrings.add("Disappearing Elements");
	    this.listOfStrings.add("Drag and Drop");
	    this.listOfStrings.add("Dropdown");
	    this.listOfStrings.add("Dynamic Content");
	    this.listOfStrings.add("Dynamic Controls");
	    this.listOfStrings.add("Dynamic Loading");
	    this.listOfStrings.add("Entry Ad");
	    this.listOfStrings.add("Exit Intent");
	    this.listOfStrings.add("File Download");
	    this.listOfStrings.add("File Upload");
	    this.listOfStrings.add("Floating Menu");
	    this.listOfStrings.add("Forgot Password");
	    this.listOfStrings.add("Form Authentication");
	    this.listOfStrings.add("Geolocation");
	    this.listOfStrings.add("Horizontal Slider");
	    this.listOfStrings.add("Infinite Scroll");
	    this.listOfStrings.add("Inputs");
	    this.listOfStrings.add("JavaScript Alerts");
	    this.listOfStrings.add("JavaScript onload event error");
	    this.listOfStrings.add("Key Presses");
	    this.listOfStrings.add("Large & Deep DOM");
	    this.listOfStrings.add("Multiple Windows");
	    this.listOfStrings.add("Nested Frames");
	    this.listOfStrings.add("Notification Messages");
	    this.listOfStrings.add("Redirect Link");
	    this.listOfStrings.add("Secure File Download");
	    this.listOfStrings.add("Shadow DOM");
	    this.listOfStrings.add("Shifting Content");
	    this.listOfStrings.add("Slow Resources");
	    this.listOfStrings.add("Sortable Data Tables");
	    this.listOfStrings.add("Status Codes");
	    this.listOfStrings.add("Typos");
	    this.listOfStrings.add("WYSIWYG Editor");
	    
	    String result ;

		this.WebElementLinksIterator = WebElementLinks.iterator();
	    List <String> listOfStringComingFromWebElements = new LinkedList<String>();
		while(this.WebElementLinksIterator.hasNext()) {
			result = WebElementLinksIterator.next().getText().split("-", 2)[0].trim();
			listOfStringComingFromWebElements.add(result);
	    }
		
		Boolean allLinksPresent = true;
		Iterator listOfStringsIterator = listOfStrings.iterator();

		String itemToValidate;
    
		while(listOfStringsIterator.hasNext()) {
			itemToValidate = listOfStringsIterator.next().toString();
			if(listOfStringComingFromWebElements.indexOf(itemToValidate) == -1) {
				allLinksPresent = false;
				break;
			} else {
				System.out.println(itemToValidate);
				allLinksPresent = true;
			}
		}
    return allLinksPresent;
  }

  public void refresh() {
    driver.navigate().refresh();
  }

  public void clickSortedTableData(){
	WebElement sortableDataTableLink = super.driver.findElement(bySortableDataTableLink);
	sortableDataTableLink.click();

  }


}
