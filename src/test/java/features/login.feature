Feature: Bookcart appication tests

  Background: 
    Given Go to Bookcart application login
    And click on login

  @smoke @regression
  Scenario: Login should be success
    And Enter username as "ortoni"
    And Enter password as "pass1234"
    When Click on login button
    Then Login shuld be success

  @regression
  Scenario: Login should not be success
    And Enter username as "ortonilaxman"
    And Enter password as "passlloo"
    When Click on login button
    But Login shuld Fail
