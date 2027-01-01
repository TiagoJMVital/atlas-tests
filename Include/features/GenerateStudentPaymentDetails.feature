Feature: Generate Student Payment Details

  Scenario: Student generates payment details for outstanding balances
    Given I launch the app
    And I loggin as a student
    When I navigate to the payments page for payment details
    Then I can generate and verify payment details