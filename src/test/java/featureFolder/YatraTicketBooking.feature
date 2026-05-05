Feature: Bus ticket booking in yatra website

  @SC1
  Scenario:Verify yatra website load correctly
    Given user navigate to yatra home page
    When  user should see yatra logo
    Then  page title should  contain "yatra"
@SC2
   Scenario: Same source and destination validation

    Given user navigate to yatra home page
    When user enter departure "Chennai"
    And user enter destination "Chennai"
    Then error message "Please select a different city" should be displayed

  @SC3
  Scenario:
    Given user navigate to yatra home page
    When user click bus button
    And user enter the departure "Bangalore"and destination "Trichy"
    And user search journey date after 4 days from today
    And user click search button
    And user apply bus type filter"AC Sleeper"
    And user search lowest price bus
    And user select seat
    And user enter boarding and dropping point
    And user enter passenger details "mani123@gmail.com" "7299230515" "Manimozhiyan" "Male" "33"
    Then user proceeding to payment page



#  1. Basic validation (logo + title)
#  2. Parameterized (from → to)
#  3. Multiple scenarios
#  4. Invalid input
#  5. Empty validation
#  6. Same city edge case
#  7. Date validation
#  8. Filter validation
#  9. Seat selection
#  10. End-to-end flow

