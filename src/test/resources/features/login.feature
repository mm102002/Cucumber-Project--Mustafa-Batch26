Feature: Login Validation for HRMs Portal
  @first @emptyusername
  Scenario: User attempts to log in with an empty username field
    When the username field is empty
    And user clicks on login button
    Then the username error message "Required" should be displayed

    @first
    Scenario: User attempts to log in with an empty password field
      When the password field is empty
      And user clicks on login button
      Then the password error  message "Required" should be displayed

      @first
    Scenario: user attempts to log in with invalid credentials
      When user enters invalid username or password
      And user clicks on login button
      Then the error message  "Invalid credentials" should be displayed

    @first
    Scenario: user should be able to correct their input and attempt to log in again
      When user enters invalid username or password
      And user clicks on login button
      And user write the correct credential
      And user clicks on the login button
      Then user should be logged in


