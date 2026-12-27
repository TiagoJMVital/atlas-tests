Feature: View Student Timetable

  Scenario: Student views their timetable
    Given I launch the app
    And I loggin as a student
    When I navigate to my timetable
    Then I can view my timetable