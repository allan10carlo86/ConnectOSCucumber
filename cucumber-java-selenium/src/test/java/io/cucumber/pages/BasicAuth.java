package io.cucumber.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class BasicAuth extends Page {

  By byMessage = By.xpath("//p[contains(text(),'Congratulations! You must have the proper credentials.')]");
  public BasicAuth(ChromeDriver driver) {
    super(driver);
  }

  public void enterCredentials(String username, String password){
    
      super.driver.get("https://" + username + ":" + password
          + "@the-internet.herokuapp.com/basic_auth");
  }

  public boolean isPageLoaded(){
    String expectedMessage = "Congratulations! You must have the proper credentials.";
    String actualMessage = super.driver.findElement(byMessage).getText();
    return actualMessage.equals(expectedMessage);
  }
    
}
