Feature: View course units (FR29)

  Scenario: Professor sees the course units they teach
    Given I launch the app
    And I loggin as a professor
    When I open the menu "My course units"
    Then I see 2 assigned course units
    And I see the course unit "Project Management" in the list
    And I see the course unit "Security and Privacy" in the list
    And I do not see the course unit "Software Architecture" in the list
