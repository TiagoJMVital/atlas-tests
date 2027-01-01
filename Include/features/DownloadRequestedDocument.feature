Feature: Download Requested Document

  Scenario: Student downloads a requested document after paying its fee
    Given I launch the app
    And I loggin as a student
    When I navigate to the documents page
    And I randomly select and request a non-free document
    Then a new document request should be created
    And the requested document should be awaiting payment
    And the payment button should be enabled
    And the download button should be disabled
    When I complete the simulated payment for the requested document
    Then the payment success message should be displayed
    And the requested document status should be Ready
    And the payment button should no longer be present
    And the download button should be enabled
    When I download the requested document
    Then the requested document should be successfully downloaded