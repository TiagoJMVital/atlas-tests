Feature: View Degree Programme Details

  Scenario: Administrator views degree programme details
    Given I launch the app
    And I loggin as the administrator "Marta Ribeiro"
    When I navigate to the degree programmes page
    Then the degree programmes table is displayed
    And the number of degree programmes matches the total degree programmes count
    And all degree programmes have an enabled View details button
    And I can view and validate the details of four randomly selected degree programmes or all if fewer are available