Feature: View course units (FR29)

  Scenario: Professor sees the course units they teach
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    When I open the menu "My course units"
    Then I see 2 assigned course units
    And I see the course unit "Project Management" in the list
    And I see the course unit "Security and Privacy" in the list

  #'Software Quality' has no professor. The others are taught by Rui Almeida.
  Scenario: Professor does not see the course units of other professors
    Given I launch the app
    And I loggin as the professor "Sofia Marques"
    When I open the menu "My course units"
    Then I see 3 assigned course units
    And I do not see the course unit "Project Management" in the list
    And I do not see the course unit "Security and Privacy" in the list
    And I do not see the course unit "Software Quality" in the list

  Scenario: Course unit without enrolled students is still in the list
    Given I launch the app
    And I loggin as the professor "Sofia Marques"
    When I open the menu "My course units"
    Then I see the course unit "Software Architecture" in the list
    And the course unit "Software Architecture" has 0 enrolled students
    And the course unit "Software Engineering Laboratory" has 1 enrolled students

  Scenario: Professor without course units sees an empty list
    Given I launch the app
    And I loggin as the administrator "Marta Ribeiro"
    And I register the new professor "Ana Ferreira"
    And I launch the app
    And I loggin as the professor "Ana Ferreira"
    When I open the menu "My course units"
    Then I see the message "You currently have no assigned course units."
    And I do not see any course unit in the list

  Scenario: Student can not open the course units of a professor
    Given I launch the app
    And I loggin as the student "Marco Costa"
    When I open the page "/professor/course-units"
    Then I see the message "Access denied"
    And I do not see any course unit in the list
