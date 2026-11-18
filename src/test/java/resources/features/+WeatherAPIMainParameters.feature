Feature: Weather API check scenarios

  # Scenario: Checking main weather parameters for the city
  # Given when system checking availability of the web resource
  # When sending request exactly for some city
  # Then we should receive response with parameters from API

  # Positive scenarios

#+  "name": "Wroclaw",
#  "id": 3081368,
#  "cod": 200
#  "timezone": 7200,


    Scenario Outline: Checking presence of the Name parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with name parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the id parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with id parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the cod parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with cod parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the timezone parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with timezone parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the base parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with base parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the visibility parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with visibility parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the dt parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with dt parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the weather condition id parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with weather condition id parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the weather main parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with weather main parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the weather description parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with weather description parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking presence of the weather icon parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with weather icon parameter from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

    # Negative scenarios

  Scenario Outline: Checking absence of the Name parameter for the city and related Error message
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive 404 response with parameter from API
    Examples:
      |city              |
      |979343432342423   |
      |QWERTYUIOP        |
      |InvalidCity123456 |







