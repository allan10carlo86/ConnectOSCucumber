package io.cucumber.pages;

import org.openqa.selenium.chrome.ChromeDriver;

public class Page {

  protected ChromeDriver driver;

  public Page(ChromeDriver driver) {
    this.driver = driver;
  }

  public void waitForPageLoad() {
    try {
      Thread.sleep(5000);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("Interrupted while waiting for the page to load", e);
    }
  }
}