Feature: Professor's course unit details (FR30)

  Scenario: Professor sees the name, enrolled students and schedule of a course unit
    Given I launch the app
    And I loggin as a professor
    And I open the menu "My course units"
    When I open the details of the course unit "Security and Privacy"
    Then I see "Course unit" with the value "Security and Privacy" in the course unit information
    And I see "Enrolled students" with the value "2" in the course unit information
    And I see the enrolled student "Marco Costa"
    And I see the enrolled student "Beatriz Rocha"
    And I see a class of "Security and Privacy" on "Monday" at "14:00" in room "A1.02"
    And I see a class of "Security and Privacy" on "Friday" at "09:00" in room "L3.01"
