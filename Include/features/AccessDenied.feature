Feature: AccessDenied
  
  Scenario: Not allow a user to access data or features that are not permitted for their role
    Given I launch the app
    When I loggin as a student
    And I navigate to a non student page
    Then I see the access denied