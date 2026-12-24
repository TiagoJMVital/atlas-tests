Feature: View submitted files (FR33)

  #Requirement -- the submission deadline of the evaluation 'Project' (Security and Privacy) must be open.
  #It is 20 days after the last database seed.
  Scenario: Professor sees and downloads a file submitted by a student
    Given I launch the app
    And I loggin as a student
    And I click on course units
    And I click on of my course units
    And I submit a new file for evaluation
    And I see that the file was received
    And I launch the app
    And I loggin as a professor
    And I open the menu "Evaluations & grades"
    When I select the course unit "Security and Privacy"
    And I click on "View submissions" of the evaluation "Project"
    Then I see the file submitted by "Marco Costa"
    When I download the submitted file
    Then the downloaded file is the one the student submitted
