Feature: Cruise Booking

  Scenario: Successfully booked Cruise
    Given the user is on the cruise page
    When the user clicks on the cruise link
    And the user selects one cruise line
    And the user selects the cruise ship
    And the user clicks on search button
    Then the user will redirect to ship page
    And display no of passengers
    And display the crew in the ship
    And display launched year
    And the selection of languages
    And the display of languages
