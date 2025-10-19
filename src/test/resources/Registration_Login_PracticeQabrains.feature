Feature: Registration the PracticeQabrains Website

  Scenario Outline:
  Given you are on the PracticeQabrains Website page
    When you are clicking the registration page
    And fill up the name as "<name>"
    And Select country as "<country>"
    And Select AccountType as "<AccountType>"
    And fillup the Email id as "<EmailId>"
    And fill up the password as "<password>"
    And fill up the ConfirmPassword as "<ConfirmPassword>"
    And click on SignUp Btn
    And click on Login Btn
    And enter the Email id as "<EmailId>"
    And enter the password as "<password>"
    Then validate the sentence as "<TEXT>"


    Examples:
      | name       | country | AccountType | EmailId                 | password    | ConfirmPassword | TEXT             |
      | Sumit das  | India   | Student     | qa_testers@qabrains.com | Password123 | Password123     | Login Successful |
      | Sumit Sahu | Japan   | Student     | qa_testers@qabrains.com | Password123 | Password123     | Login Successful |

