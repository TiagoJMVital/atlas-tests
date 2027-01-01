Feature: View Degree Applicants

  Scenario: Administrator views applicants for degree programmes
    Given I launch the app
    And I loggin as an administrator
    When I navigate to the degree programmes page
    Then I can view and verify applicants for each degree programme