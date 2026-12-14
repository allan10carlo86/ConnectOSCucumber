package io.cucumber.pages;

import java.util.LinkedList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.helpers.ValidationCsvReader;

public class Tables {

  protected ChromeDriver driver;
  ValidationCsvReader csvReader;
  public Tables(ChromeDriver driver) {
    this.driver = driver;
    this.csvReader = new ValidationCsvReader();
  }

  public LinkedList<LinkedList<String>> extractTableData() {
     LinkedList<LinkedList<String>> table = new LinkedList<>();

    LinkedList<String> headerRow = new LinkedList<>();
    List<WebElement> headerData = driver.findElements(
        By.xpath("//table[@id='table1']//thead/tr/th//span"));

    for (WebElement header : headerData) {
      headerRow.add(header.getText().trim());
    }
    table.add(headerRow);

    List<WebElement> bodyRows = driver.findElements(By.xpath("//table[@id='table1']//tbody//tr"));

    for (WebElement row : bodyRows) {
      LinkedList<String> bodyRow = new LinkedList<>();
      List<WebElement> columns = row.findElements(By.tagName("td"));

      for (WebElement column : columns) {
        bodyRow.add(column.getText().trim());
      }
      table.add(bodyRow);
    }
    return table;
  }

  public boolean validateTableData(LinkedList<LinkedList<String>> actualTableData) throws java.io.IOException {

    LinkedList<LinkedList<String>> expectedTableData = this.csvReader.read("files/Validation.csv");
    return expectedTableData.equals(actualTableData);
  }
}