Feature: Publish evaluation grade sheet (FR35)

  #Requirement -- the grade sheet of 'Quiz 1' (Security and Privacy) must still be a draft.
  #Publishing can not be undone, so reset the database before running this test again:
  #docker compose exec backend python -m db.seed
  Scenario: Professor publishes a grade sheet and the student sees the grade
    Given I launch the app
    And I loggin as a student
    And I open the menu "Academic record"
    And I view the published grade sheet of "Security and Privacy"
    And I do not see a grade for "Quiz 1" of "Security and Privacy"
    And I launch the app
    And I loggin as a professor
    And I open the menu "Evaluations & grades"
    And I select the course unit "Security and Privacy"
    And I click on "View grade sheet" of the evaluation "Quiz 1"
    And the grade sheet of "Quiz 1" has the status "Draft"
    When I click on "Publish grade sheet" of the evaluation "Quiz 1"
    And I click on "Confirm publish" of the evaluation "Quiz 1"
    Then I see the message "Grade sheet published successfully" in the evaluation "Quiz 1"
    And the grade sheet of "Quiz 1" has the status "Published"
    And I can not edit the grade of "Marco Costa" in "Quiz 1"
    When I launch the app
    And I loggin as a student
    And I open the menu "Academic record"
    And I view the published grade sheet of "Security and Privacy"
    Then I see the grade "14 / 20" for "Quiz 1" of "Security and Privacy"
