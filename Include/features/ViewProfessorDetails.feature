Feature: View Professor Details

  Scenario: Administrator views professor details
    Given I launch the app
    And I loggin as the administrator "Marta Ribeiro"
    When I retrieve the professor count from the administrator dashboard
    And I navigate to the faculty and staff page
    Then the faculty and staff table is displayed
    And the number of active professors matches the dashboard count
    And all professors have an enabled View details button
    And I can view and validate the details of at least four professors or all if fewer are available