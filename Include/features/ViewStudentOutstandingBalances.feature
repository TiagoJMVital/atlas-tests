Feature: View Student Outstanding Balances

  Scenario: Student views their outstanding balances
    Given I launch the app
    And I loggin as a student
    When I navigate to my payments
    Then I can view my outstanding balances