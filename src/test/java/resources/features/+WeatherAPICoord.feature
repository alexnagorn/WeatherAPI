Feature: Weather API check scenarios

  # Scenario: Checking main weather parameters for the city
  # Given when system checking availability of the web resource
  # When sending request exactly for some city
  # Then we should receive response with coordinate parameters from API

  # Positive scenarios

#  "coord": {
#  "lon": 17.03,
#  "lat": 51.1
#  }

    Scenario Outline: Checking presence of the longitude coordinate parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with longitude coordinate parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the latitude coordinate parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with latitude coordinate parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

    # Negative scenarios

  Scenario Outline: Checking type of the non-alphabetical longitude parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should not receive alphabetical longitude response parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking type of the non-alphabetical latitude parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should not receive alphabetical latitude response parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking type of the non-alphabetical longitude parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should not receive negative longitude response parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking type of the non-alphabetical latitude parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should not receive negative latitude response parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |









