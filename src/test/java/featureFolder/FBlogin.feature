Feature: Login into FaceBook

  Scenario: Validate FaceBook invalid login page
    Given user navigate Facebook home page
    When  user enter username and password
    And user click the login button
    Then user see verification page

  Scenario: validate Facebook valid login page
    Given user navigate Facebook home page
    When user enter username and password
    And user click the login button
    Then user should navigate to user homepage

  Scenario: validate Facebook login with Empty data
    Given user navigate Facebook home page
    When user click the login button
    Then  user should see validation message