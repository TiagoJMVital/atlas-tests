Feature: View Student Document Requests

  Scenario: Student views their document request details
    Given I launch the app
    And I loggin as a student
    When I navigate to my documents
    Then I can view my document requests