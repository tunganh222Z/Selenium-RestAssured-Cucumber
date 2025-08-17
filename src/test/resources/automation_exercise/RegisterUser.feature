Feature: test feature

  @testHelloWorld
  Scenario Outline: test <testcase>
    When Open url automationexercise.com
    Then Navigate to SignUp Login page
#    And Input to SignUp Text Boxes
#      | userName   | password   |
#      | <userName> | <password> |
#    Then Verify result
    Examples:
      | testcase                     | userName | password |
      | TC_01_SIGN_UP_userName_blank |          |          |
      | TC_01_SIGN_UP_password_blank |          |          |
      | TC_01_SIGN_UP_validUser      |          |          |