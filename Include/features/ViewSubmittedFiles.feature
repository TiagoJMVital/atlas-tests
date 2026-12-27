Feature: View submitted files (FR33)

  #Requirement -- the submission deadline of the evaluation 'Project' (Security and Privacy) must be open.
  #It is 20 days after the last database seed.
  Scenario: Professor sees and downloads a file submitted by a student
    Given I launch the app
    And I loggin as the student "Marco Costa"
    And I open the menu "Course units"
    And I open the course unit "Security and Privacy"
    And I submit the file "report.txt"
    And I see that the file "report.txt" was received
    And I launch the app
    And I loggin as the professor "Rui Almeida"
    When I open the submissions of "Project" in "Security and Privacy"
    Then I see the file "report.txt" submitted by "Marco Costa"
    When I download the file "report.txt"
    Then the downloaded file "report.txt" is the one the student submitted

  Scenario: Files of several students are listed under the right student
    Given I launch the app
    And I loggin as the student "Marco Costa"
    And I open the menu "Course units"
    And I open the course unit "Security and Privacy"
    And I submit the file "first version.txt"
    And I see that the file "first version.txt" was received
    And I submit the file "versão final (v2).txt"
    And I see that the file "versão final (v2).txt" was received
    And I launch the app
    And I loggin as the student "Beatriz Rocha"
    And I open the menu "Course units"
    And I open the course unit "Security and Privacy"
    And I submit the file "beatriz.txt"
    And I see that the file "beatriz.txt" was received
    And I launch the app
    And I loggin as the professor "Rui Almeida"
    When I open the submissions of "Project" in "Security and Privacy"
    Then I see the file "first version.txt" submitted by "Marco Costa"
    And I see the file "versão final (v2).txt" submitted by "Marco Costa"
    And I see the file "beatriz.txt" submitted by "Beatriz Rocha"
    And I do not see the file "beatriz.txt" submitted by "Marco Costa"
    When I download the file "versão final (v2).txt"
    Then the downloaded file "versão final (v2).txt" is the one the student submitted

  Scenario: Rejected files do not reach the professor
    Given I launch the app
    And I loggin as the student "Marco Costa"
    And I open the menu "Course units"
    And I open the course unit "Security and Privacy"
    When I submit the empty file "empty.txt"
    Then I see the message "Upload failed"
    When I reload the page
    And I submit the file "not allowed.html"
    Then I see the message "Upload failed"
    When I launch the app
    And I loggin as the professor "Rui Almeida"
    And I open the submissions of "Project" in "Security and Privacy"
    Then I do not see the file "empty.txt" submitted by "Marco Costa"
    And I do not see the file "not allowed.html" submitted by "Marco Costa"

  Scenario: Evaluation without submitted files
    Given I launch the app
    And I loggin as the professor "Rui Almeida"
    When I open the submissions of "Quiz 1" in "Security and Privacy"
    Then I see the message "No submissions yet" in the evaluation "Quiz 1"

  Scenario: Professor can not see the files of the course units of other professors
    Given I launch the app
    And I loggin as the professor "Sofia Marques"
    When I open the menu "Evaluations & grades"
    Then I can not choose the course unit "Security and Privacy"

  Scenario: Professor without course units has no submitted files to see
    Given I launch the app
    And I loggin as the administrator "Marta Ribeiro"
    And I register the new professor "Ana Ferreira"
    And I launch the app
    And I loggin as the professor "Ana Ferreira"
    When I open the menu "Evaluations & grades"
    Then I see the message "You do not have any assigned course units."
