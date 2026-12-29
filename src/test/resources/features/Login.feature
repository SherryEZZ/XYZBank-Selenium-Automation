Feature: Customer Login

  Scenario: Successful customer login
    Given the user is on the bank home page
    When the user clicks on Customer Login
    And the user selects "Harry Potter" from the customer list
    And the user clicks on Login
    Then the customer account page should be displayed
    And the customer name should be "Harry Potter"