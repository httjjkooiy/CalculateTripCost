Feature: TripAdvisor Hotel Search Functionality

  Scenario: Successful hotel search and room selection for Nairobi
    Given the user is on the tripadvisor Home page
    When the user clicks on the Hotels button
    And the user clicks on the search button
    And the user searches Nairobi
    And the user clicks on Nairobi Hotels icon
    And the user selects the check-in and check-out dates
    And the user click on booking button
    And the user selects the number of rooms
    And the user selects people
    And the user clicks Update
    Then the user clicks on rating
    And the user selects the top rated hotel name
    And the user displays the top rated hotel amount for 3 people