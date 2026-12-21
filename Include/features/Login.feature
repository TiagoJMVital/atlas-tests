Feature: Login
  
  Scenario: Login Successfuly
    Given I launch the app
    And I see the login form
    When I enter my credentials
    And I click on the login button
    Then I see my student dashboard
    
  Scenario: Login Successfuly as professor
    Given I launch the app
    And I see the login form
    When I enter my professor credentials
    And I click on the login button
    Then I see my professor dashboard
    
  Scenario: Login Successfuly as admin
    Given I launch the app
    And I see the login form
    When I enter my admin credentials
    And I click on the login button
    Then I see my admin dashboard
    
  Scenario: Invalid email
    Given I launch the app
    And I see the login form
    When I enter a invalid email
    And I click on the login button
    Then I see the invalid email error
    
  Scenario: Invalid credentials
    Given I launch the app
    And I see the login form
    When I enter a non existing email
    And I enter an incorret password
    And I click on the login button
    Then I see the wrong credentials error
    
  Scenario: Blank credentials
    Given I launch the app
    And I see the login form
    When I click on the login button
    Then I see the blank credentials error