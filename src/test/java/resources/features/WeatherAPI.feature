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

  Scenario Outline: Checking weather temperature parameters for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get temperature
    Then System should receive response with temperature from API
    Examples:
      |city     |
      |Berlin   |
      |London   |
      |Wroclaw  |

  Scenario Outline: Checking weather max temperature parameters for the city
    Given web resource openweathermap should be available for access
    When sending request for city "<city>" to get response
    Then System should receive response with temp_max parameter from API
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
      |NoSuchCityXq7m1 |
      |NoSuchCityYv8p2 |
      |NoSuchCityZw9r3 |



    # Method for all parameters

#  Scenario Outline: Checking all weather parameters for the city V2
#    Given web resource openweathermap should be available for access
#    When sending request for city "<city>" to get "<parameter1>"/"<parameter2>"
#    Then System should receive parameter  from API
#    Examples:
#      |city     | paraberlin  meter1 | parameter2 |
#      |Berlin   | mname       |  temp      |






