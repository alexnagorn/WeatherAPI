Feature: Weather API check scenarios

  # Scenario: Checking main weather parameters for the city
  # Given when system checking availability of the web resource
  # When sending request exactly for some city
  # Then we should receive response with wind parameters from API

  # Positive scenarios

#  "wind": {
#  "speed": 3.6,
#  "deg": 340
#  }

    @
    Scenario Outline: Checking presence of the wind speed parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with wind speed parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |
      |Funchal  |

  Scenario Outline: Checking presence of the wind degrees parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with wind degrees parameter from API


    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |
      |Funchal  |

    # Negative scenarios

  Scenario Outline: Checking absence of the Name parameter for the city and related Error message
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive negative wind speed response parameter from API
    Examples:
      |city              |
      |979343432342423   |
      |QWERTYUIOP        |
      |InvalidCity123456 |







