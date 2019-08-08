Feature: Weather API check scenarios

#  API response :
#  {
#+  "coord": {
#+           "lon": 13.39,
#+           "lat": 52.52
#            },
#  "weather": [
#               {
#                "id": 800,
#                "main": "Clear",
#                "description": "clear sky",
#                "icon": "01d"
#                }
#             ],
#  "base": "stations",
#+  "main": {
#+            "temp": 297.52,
#+             "pressure": 1010,
#+             "humidity": 47,
#+             "temp_min": 295.93,
#+             "temp_max": 299.26
#           },
#+  "visibility": 10000,
#+  "wind":   {
#+             "speed": 2.6,
#             "deg": 170
#            },
#   "clouds": {
#             "all": 0
#            },
#  "dt": 1565022593,
#  "sys": {
#             "type": 1,
#             "id": 1275,
#             "message": 0.0084,
#             "country": "DE",
#             "sunrise": 1564975910,
#             "sunset": 1565031185
#         },
#  "timezone": 7200,
#  "id": 2950159,
#  "name": "Berlin",
#  "cod": 200
#  }

  # Scenario: Checking weather parameters for the city
  # Given when system checking availability of the web resource
  # When sending request exactly for some city
  # Then we should receive response with temperature from API
  #
  #    Get following parameter
  #    "main":"temp" that should be equal to some value
  #    and assert that it is not null

  Scenario Outline: Checking weather longitude parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get longitude
    Then System should receive response with longitude from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking weather latitude parameter for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get latitude
    Then System should receive response with latitude from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking weather temperature parameters for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get temperature
    Then System should receive response with temperature from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking weather pressure parameters for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get pressure
    Then System should receive response with pressure from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking weather humidity parameters for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get humidity
    Then System should receive response with humidity from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking weather maximum temperature parameters for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with parameter from API
    Examples:
      |city     |
      |Berlin   |
    # |London   |
    # |Wroclaw  |

  Scenario Outline: Checking weather minimum temperature parameters for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get minimum temperature
    Then System should receive response with minimum temperature from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking weather visibility parameters for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get visibility
    Then System should receive response with visibility from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking weather wind speed parameters for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get wind speed
    Then System should receive response with wind speed from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking weather timezone parameters for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get timezone
    Then System should receive response with timezone from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking weather Id parameters for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get Id
    Then System should receive response with Id from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking weather name parameters for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get name
    Then System should receive response with name from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking weather cod parameters for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get cod
    Then System should receive response with cod from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

# Negative scenarios

  Scenario Outline: Checking wrong weather temperature parameters for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get temperature
    Then System should not receive response with temperature from API
    Examples:
      |city     |
      |city     |
      |12trcg3tgct    |
      |!1234    |



    # Method for all parameters

#  Scenario Outline: Checking all weather parameters for the city V2
#    Given web resource openweathermap should be available for access
#    When sending request for city "<city>" to get "<parameter1>"/"<parameter2>"
#    Then System should receive parameter  from API
#    Examples:
#      |city     | paraberlin  meter1 | parameter2 |
#      |Berlin   | mname       |  temp      |






