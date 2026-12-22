Feature: View Aplication Deatils

  Scenario: View Aplication Deatils
    Given I launch the app
    And I loggin as a student
    When I click on Degrees and applications
    And I click on my applications
    Then I see my applications