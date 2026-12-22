Feature: Apply for a degree

  #Requirement -- as a admin, create a degree (name 'Test-degree')
  Scenario: Apply for a degree
    Given I launch the app
    And I loggin as a student
    And I click on degrees
    When I click on apply for a degree
    And I write a motivation
    Then I see application status