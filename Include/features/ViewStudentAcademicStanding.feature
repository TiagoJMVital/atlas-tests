Feature: View Student Academic Standing

  Scenario: Student views academic standing information
    Given I launch the app
    And I loggin as a student
    When I navigate to my academic record
    Then I can view my academic standing information