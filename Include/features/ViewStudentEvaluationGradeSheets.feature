Feature: View Student Evaluation Grade Sheets

  Scenario: Student views published evaluation grade sheets
    Given I launch the app
    And I loggin as a student
    When I access the academic record for grade sheets
    Then I can view the academic record sections
    And I can view the evaluation grade sheet for each course with a View button