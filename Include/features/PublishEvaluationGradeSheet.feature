Feature: Publish evaluation grade sheet (FR35)

  #Requirement -- the grade sheet of 'Quiz 1' (Security and Privacy) must still be a draft.
  #Publishing can not be undone, so it is the last scenario. Reset the database before running this test again:
  #docker compose exec backend python -m db.seed
  Scenario: Grade sheet that was never saved can not be published
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    When I open the grade sheet of "Final exam" in "Security and Privacy"
    Then I see the message "Save the grade sheet before publishing." in the evaluation "Final exam"
    And I can not click on "Publish grade sheet" of the evaluation "Final exam"

  Scenario: Grade sheet with a missing grade can not be published
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    And I open the grade sheet of "Project" in "Security and Privacy"
    When I enter the grade "12" for "Marco Costa" in "Project"
    And I click on "Save grades" of the evaluation "Project"
    Then I see the message "All enrolled students must have a saved grade before publishing." in the evaluation "Project"
    And I can not click on "Publish grade sheet" of the evaluation "Project"

  Scenario: Grade sheet with unsaved changes can not be published
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    And I open the grade sheet of "Quiz 1" in "Security and Privacy"
    When I enter the grade "15" for "Marco Costa" in "Quiz 1"
    Then I see the message "Unsaved changes" in the evaluation "Quiz 1"
    And I can not click on "Publish grade sheet" of the evaluation "Quiz 1"

  Scenario: Professor cancels the publication
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    And I open the grade sheet of "Quiz 1" in "Security and Privacy"
    When I click on "Publish grade sheet" of the evaluation "Quiz 1"
    And I click on "Cancel" of the evaluation "Quiz 1"
    And I reload the page
    And I open the grade sheet of "Quiz 1" in "Security and Privacy"
    Then the grade sheet of "Quiz 1" has the status "Draft"

  Scenario: Published grade sheet can not be published again
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    When I open the grade sheet of "Lab report 1" in "Security and Privacy"
    Then the grade sheet of "Lab report 1" has the status "Published"
    And I do not see the button "Publish grade sheet" in the evaluation "Lab report 1"

  Scenario: Professor publishes a grade sheet and each student sees their own grade
    Given I launch the app
    And I loggin as the student "Marco Costa"
    And I open the menu "Academic record"
    And I view the published grade sheet of "Security and Privacy"
    And I do not see a grade for "Quiz 1" of "Security and Privacy"
    And I launch the app
    And I loggin as the professor "Rui Almeida"
    And I open the grade sheet of "Quiz 1" in "Security and Privacy"
    And the grade sheet of "Quiz 1" has the status "Draft"
    When I click on "Publish grade sheet" of the evaluation "Quiz 1"
    And I click on "Confirm publish" of the evaluation "Quiz 1"
    Then I see the message "Grade sheet published successfully" in the evaluation "Quiz 1"
    When I reload the page
    And I open the grade sheet of "Quiz 1" in "Security and Privacy"
    Then the grade sheet of "Quiz 1" has the status "Published"
    And I can not edit the grade of "Marco Costa" in "Quiz 1"
    When I launch the app
    And I loggin as the student "Marco Costa"
    And I open the menu "Academic record"
    And I view the published grade sheet of "Security and Privacy"
    Then I see the grade "14 / 20" for "Quiz 1" of "Security and Privacy"
    When I launch the app
    And I loggin as the student "Beatriz Rocha"
    And I open the menu "Academic record"
    And I view the published grade sheet of "Security and Privacy"
    Then I see the grade "11 / 20" for "Quiz 1" of "Security and Privacy"
