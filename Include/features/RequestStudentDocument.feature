
Feature: Request Student Document

  Scenario: Student requests a paid document
    Given I launch the app
    And I loggin as a student
    When I navigate to the documents page
    And I select a paid document
    And I select a document request purpose
    And I submit the document request
    Then a new document request should appear in My requests
    And the requested document name and fee should match the selected document
    And the Pay button should be enabled
    And the Download button should be disabled

  Scenario: Student requests a free document
    Given I launch the app
    And I loggin as a student
    When I navigate to the documents page
    And I select a free document
    And I select a document request purpose
    And I submit the document request
    Then a new document request should appear in My requests
    And the requested document name and fee should match the selected document
    And the Pay button should not be available or enabled
    And the requested document status should be Ready
    And the Download button should be enabled