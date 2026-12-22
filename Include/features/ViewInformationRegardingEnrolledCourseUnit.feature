Feature: View Information Regarding Enrolled Course Unit

  Scenario: View Information Regarding Enrolled Course Unit
    Given I launch the app
    And I loggin as a student
    When I click on course units
    And I click on of my course units
    Then I see the course unit information