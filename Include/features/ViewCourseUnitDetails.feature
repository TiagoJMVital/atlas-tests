Feature: View Course Unit Details

  Scenario: Administrator views course unit details
    Given I launch the app
    And I loggin as the administrator "Marta Ribeiro"
    When I navigate to the course units page
    And I reset all course unit filters
    Then the course unit count should match the total
    And every course unit should have an enabled view details button
    And I can view the correct details of up to four randomly selected course units