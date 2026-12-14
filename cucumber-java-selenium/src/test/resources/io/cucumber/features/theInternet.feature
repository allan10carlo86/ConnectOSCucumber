Feature: The Internet
  This feature covers (some) Example pages on 'the-internet.herokuapp.com'

  @TEST_TI_0001
  Scenario: Homepage has a list of links to Expected examples
    Given the page under test is 'https://the-internet.herokuapp.com'
    When A Href Links are extracted
    Then A Href Links are validated

  @TEST_TI_0001
  Scenario: Basic Auth allows validated access
     Given the page under test is 'https://the-internet.herokuapp.com'
     When the 'Basic Auth' example is clicked
     And Valid credentials of username 'admin' and password 'admin' are supplied
     Then Basic Auth Home Page should be displayed

  @TEST_TI_0001
  Scenario: Sortable Data Tables - Example 1 displays the expected 4 results
    Given the page under test is 'https://the-internet.herokuapp.com'
    When the Sortable Data Table is Clicked
    And Extract the Table Data
    Then Validate the Table Data 