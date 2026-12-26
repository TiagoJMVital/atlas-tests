Feature: Professor's schedule (FR31)

  Scenario: Professor sees their weekly schedule
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    When I open the menu "My schedule"
    Then I see the page "My schedule"
    And I see a class of "Project Management" on "Monday" at "09:00" in room "A1.01"
    And I see a class of "Security and Privacy" on "Monday" at "14:00" in room "A1.02"
    And I see a class of "Project Management" on "Wednesday" at "14:00" in room "B2.03"
    And I see a class of "Security and Privacy" on "Friday" at "09:00" in room "L3.01"

  #'Software Architecture' is taught by Sofia Marques but has no classes.
  Scenario: Professor does not see the classes of other professors or of a course unit without classes
    Given I launch the app
    And I loggin as the professor "Sofia Marques"
    When I open the menu "My schedule"
    Then I see a class of "Software Engineering Laboratory" on "Tuesday" at "09:00" in room "A1.02"
    And I see a class of "Introduction to Programming" on "Tuesday" at "14:00" in room "A1.01"
    And I see a class of "Software Engineering Laboratory" on "Thursday" at "11:00" in room "B2.05"
    And I do not see any class of "Project Management"
    And I do not see any class of "Security and Privacy"
    And I do not see any class of "Software Architecture"

  Scenario: Professor without course units sees an empty schedule
    Given I launch the app
    And I loggin as the administrator "Marta Ribeiro"
    And I register the new professor "Ana Ferreira"
    And I launch the app
    And I loggin as the professor "Ana Ferreira"
    When I open the menu "My schedule"
    Then I see the page "My schedule"
    And I see the message "No classes are scheduled."

  #The two course units are in different degrees, so the administrator can give them the same hour.
  #The new class stays in the database and is used again if the test is repeated.
  Scenario: Professor sees two classes that overlap
    Given I launch the app
    And I loggin as the administrator "Marta Ribeiro"
    And I create a class of "Introduction to Programming" on "Tuesday" at "09:00" in room "B1.01"
    And I launch the app
    And I loggin as the professor "Sofia Marques"
    When I open the menu "My schedule"
    Then I see a class of "Software Engineering Laboratory" on "Tuesday" at "09:00" in room "A1.02"
    And I see a class of "Introduction to Programming" on "Tuesday" at "09:00" in room "B1.01"
    And the classes of "Software Engineering Laboratory" and "Introduction to Programming" on "Tuesday" at "09:00" are side by side
