Feature: Professor's schedule (FR31)

  Scenario: Professor sees their weekly schedule
    Given I launch the app
    And I loggin as a professor
    When I open the menu "My schedule"
    Then I see the page "My schedule"
    And I see a class of "Project Management" on "Monday" at "09:00" in room "A1.01"
    And I see a class of "Security and Privacy" on "Monday" at "14:00" in room "A1.02"
    And I see a class of "Project Management" on "Wednesday" at "14:00" in room "B2.03"
    And I see a class of "Security and Privacy" on "Friday" at "09:00" in room "L3.01"
    And I do not see a class of "Software Engineering Laboratory" on "Tuesday" at "09:00" in room "A1.02"
