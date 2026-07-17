Feature: Automation cucumber project

#  Scenario: User login
#    Given user opens the browser
#    And user enters credentials

  Scenario: User login with valid credentials
    Given user opens the sauce demo website in browser
    And user enters username "standard_user"
    And user enters password "secret_sauce"
    Then user clicks on the login button
    And user verifies the login is successful
