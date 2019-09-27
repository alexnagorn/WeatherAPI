Feature: Weather API check scenarios

  # Scenario: Checking main weather parameters for the city
  # Given when system checking availability of the web resource
  # When sending request exactly for some city
  # Then we should receive response with sys parameters from API

  # Positive scenarios

#  "sys": {
#  "type": 1,
#  "id": 1715,
#  "message": 0.0074,
#  "country": "PL",
#  "sunrise": 1567483665,
#  "sunset": 1567532129
#  },

    Scenario Outline: Checking presence of the sys type parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with sys type parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the sys id parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with sys id parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the sys message parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with sys message parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the sys country parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with sys country parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the sys sunrise parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with sys sunrise parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the sys sunset parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with sys sunset parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |







