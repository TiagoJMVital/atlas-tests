Feature: Fill evaluation grade sheet (FR34)

  #Requirement -- the grade sheet of 'Quiz 1' (Security and Privacy) must still be a draft.
  #If it was already published, reset the database: docker compose exec backend python -m db.seed
  Background:
    Given I launch the app
    And I loggin as a professor
    And I open the menu "Evaluations & grades"
    And I select the course unit "Security and Privacy"
    And I click on "View grade sheet" of the evaluation "Quiz 1"

  Scenario: The grade sheet has every enrolled student
    Then I see "Marco Costa" in the grade sheet of "Quiz 1"
    And I see "Beatriz Rocha" in the grade sheet of "Quiz 1"

  Scenario: Save a grade
    When I enter the grade "15.5" for "Marco Costa" in "Quiz 1"
    And I click on "Save grades" of the evaluation "Quiz 1"
    Then I see the message "Grades saved successfully" in the evaluation "Quiz 1"
    When I reload the page
    And I select the course unit "Security and Privacy"
    And I click on "View grade sheet" of the evaluation "Quiz 1"
    Then the grade of "Marco Costa" in "Quiz 1" is "15.5"
    When I enter the grade "14" for "Marco Costa" in "Quiz 1"
    And I click on "Save grades" of the evaluation "Quiz 1"
    Then I see the message "Grades saved successfully" in the evaluation "Quiz 1"

  Scenario Outline: Reject the incorrect grade <grade>
    When I enter the grade "<grade>" for "Marco Costa" in "Quiz 1"
    And I click on "Save grades" of the evaluation "Quiz 1"
    Then I see the message "Invalid grades" in the evaluation "Quiz 1"
    And I see the grade error "<error>" for "Marco Costa" in "Quiz 1"

    Examples:
      | grade | error                                         |
      | 21    | The grade must be between 0 and 20.           |
      | -1    | Enter a number with up to two decimal places. |
      | abc   | Enter a number with up to two decimal places. |
