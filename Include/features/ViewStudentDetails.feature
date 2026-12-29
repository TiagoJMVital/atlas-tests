
Feature: View Student Details

  Scenario: Administrator views student details
    Given I launch the app
And I loggin as the administrator "Marta Ribeiro"
    When I navigate to the administrator dashboard
    And I record the total number of registered students
    And I navigate to the students and applicants page
    Then the number of student records should match the dashboard count
    And every student record should have an enabled View details button
    When I randomly select up to four distinct students
    Then I should be able to view the details of each selected student
    And the student number in each personal information section should match the selected student record
