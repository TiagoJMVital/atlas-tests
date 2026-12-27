Feature: Professor's course unit details (FR30)

  Scenario: Professor sees the name, enrolled students and schedule of a course unit
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    And I open the menu "My course units"
    When I open the details of the course unit "Security and Privacy"
    Then I see "Course unit" with the value "Security and Privacy" in the course unit information
    And I see "Enrolled students" with the value "2" in the course unit information
    And I see the enrolled student "Marco Costa"
    And I see the enrolled student "Beatriz Rocha"
    And I see a class of "Security and Privacy" on "Monday" at "14:00" in room "A1.02"
    And I see a class of "Security and Privacy" on "Friday" at "09:00" in room "L3.01"

  #Marco Costa passed 'Project Management' last year, so he is no longer enrolled.
  Scenario: Student of a previous year is not in the enrolled students
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    And I open the menu "My course units"
    When I open the details of the course unit "Project Management"
    Then I see "Enrolled students" with the value "1" in the course unit information
    And I see the enrolled student "Beatriz Rocha"
    And I do not see the enrolled student "Marco Costa"

  Scenario: Course unit without enrolled students and without classes
    Given I launch the app
    And I loggin as the professor "Sofia Marques"
    And I open the menu "My course units"
    When I open the details of the course unit "Software Architecture"
    Then I see "Enrolled students" with the value "0" in the course unit information
    And I see the message "No students are enrolled in this course unit."
    And I see the message "No classes are scheduled."

  #Course unit 2 is 'Software Architecture', taught by Sofia Marques. Course unit 9999 does not exist.
  Scenario Outline: Professor can not open <case> by its address
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    When I open the page "/professor/course-units/<id>"
    Then I see the message "Course unit unavailable"
    And I do not see the course unit information

    Examples:
      | case                                | id   |
      | the course unit of other professor  | 2    |
      | a course unit that does not exist   | 9999 |
