Feature: Fill evaluation grade sheet (FR34)

  #Requirement -- the grade sheet of 'Quiz 1' (Security and Privacy) must still be a draft.
  #If it was already published, reset the database: docker compose exec backend python -m db.seed
  Scenario: The grade sheet has every enrolled student
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    When I open the grade sheet of "Quiz 1" in "Security and Privacy"
    Then I see "Marco Costa" in the grade sheet of "Quiz 1"
    And I see "Beatriz Rocha" in the grade sheet of "Quiz 1"

  #0 and 20 are the limits. The grade goes back to 14 at the end, so the test can be repeated.
  Scenario Outline: Save the grade <grade>
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    And I open the grade sheet of "Quiz 1" in "Security and Privacy"
    When I enter the grade "<grade>" for "Marco Costa" in "Quiz 1"
    And I click on "Save grades" of the evaluation "Quiz 1"
    Then I see the message "Grades saved successfully" in the evaluation "Quiz 1"
    When I reload the page
    And I open the grade sheet of "Quiz 1" in "Security and Privacy"
    Then the grade of "Marco Costa" in "Quiz 1" is "<saved>"
    When I enter the grade "14" for "Marco Costa" in "Quiz 1"
    And I click on "Save grades" of the evaluation "Quiz 1"
    Then I see the message "Grades saved successfully" in the evaluation "Quiz 1"

    Examples:
      | grade | saved |
      | 0     | 0     |
      | 20    | 20    |
      | 12.25 | 12.25 |
      | 15,5  | 15.5  |

  Scenario Outline: Reject the incorrect grade <grade>
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    And I open the grade sheet of "Quiz 1" in "Security and Privacy"
    When I enter the grade "<grade>" for "Marco Costa" in "Quiz 1"
    And I click on "Save grades" of the evaluation "Quiz 1"
    Then I see the message "Invalid grades" in the evaluation "Quiz 1"
    And I see the grade error "<error>" for "Marco Costa" in "Quiz 1"

    Examples:
      | grade  | error                                         |
      | 20.01  | The grade must be between 0 and 20.           |
      | -1     | Enter a number with up to two decimal places. |
      | 15.555 | Enter a number with up to two decimal places. |
      | abc    | Enter a number with up to two decimal places. |

  Scenario: Reject an empty grade when the student already has one
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    And I open the grade sheet of "Quiz 1" in "Security and Privacy"
    When I clear the grade of "Marco Costa" in "Quiz 1"
    And I click on "Save grades" of the evaluation "Quiz 1"
    Then I see the message "Invalid grades" in the evaluation "Quiz 1"
    And I see the grade error "Enter a grade. Clearing saved grades is not supported here." for "Marco Costa" in "Quiz 1"

  Scenario: One incorrect grade stops all the grades from being saved
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    And I open the grade sheet of "Quiz 1" in "Security and Privacy"
    When I enter the grade "18" for "Marco Costa" in "Quiz 1"
    And I enter the grade "21" for "Beatriz Rocha" in "Quiz 1"
    And I click on "Save grades" of the evaluation "Quiz 1"
    Then I see the message "Invalid grades" in the evaluation "Quiz 1"
    When I reload the page
    And I open the grade sheet of "Quiz 1" in "Security and Privacy"
    Then the grade of "Marco Costa" in "Quiz 1" is "14"
    And the grade of "Beatriz Rocha" in "Quiz 1" is "11"

  Scenario: Save without changes
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    And I open the grade sheet of "Quiz 1" in "Security and Privacy"
    When I click on "Save grades" of the evaluation "Quiz 1"
    Then I see the message "No changes to save" in the evaluation "Quiz 1"

  Scenario: Evaluation that was not graded yet
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    When I open the grade sheet of "Final exam" in "Security and Privacy"
    Then the grade sheet of "Final exam" has the status "Draft"
    And the grade of "Marco Costa" in "Final exam" is empty
    And the grade of "Beatriz Rocha" in "Final exam" is empty

  Scenario: Published grade sheet can not be changed
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    When I open the grade sheet of "Lab report 1" in "Security and Privacy"
    Then the grade sheet of "Lab report 1" has the status "Published"
    And I can not edit the grade of "Marco Costa" in "Lab report 1"
    And I do not see the button "Save grades" in the evaluation "Lab report 1"

  Scenario: Course unit without enrolled students has no grades to fill
    Given I launch the app
    And I loggin as the administrator "Marta Ribeiro"
    And I register the new professor "Ana Ferreira"
    And I assign the professor "Ana Ferreira" to the course unit "Software Quality"
    And I launch the app
    And I loggin as the professor "Ana Ferreira"
    When I open the grade sheet of "Final exam" in "Software Quality"
    Then I see the message "No enrolled students" in the evaluation "Final exam"
    And I do not see the button "Save grades" in the evaluation "Final exam"
