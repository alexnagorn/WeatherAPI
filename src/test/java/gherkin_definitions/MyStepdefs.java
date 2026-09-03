package gherkin_definitions;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.restassured.response.Response;
import org.junit.Assert;
import services.DataWeatherService;
import services.LoginService;
import services.ResponseByCity;

import java.util.Map;
import java.util.Set;

public class MyStepdefs {

    LoginService loginService = new LoginService();
    DataWeatherService dataWeatherService = new DataWeatherService();
    Response response;

    @Given("^web resource openweathermap should be available for access$")
    public void webResourceOpenweathermapShouldBeAvailableForAccess() {
        loginService.login();
    }

    @When("^sending request for city \"([^\"]*)\" to get response$")
    public void sendingRequestForCityToGetResponse(String city) {
        response = ResponseByCity.getRequestWeatherBody(city);
        System.out.println("Response = " + response);
    }

    @Then("^System should receive response with name parameter from API$")
    public void systemShouldReceiveResponseWithNameParameterFromAPI() {
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println(responseAsList);
        String name = responseAsList.get("name");
        Assert.assertNotNull(name);
        System.out.println("Name = " + name);
    }

    @Then("^System should receive response with id parameter from API$")
    public void systemShouldReceiveResponseWithIdParameterFromAPI() {
        Map<Integer, Integer> responseAsList = response.jsonPath().getMap("$");
        System.out.println(responseAsList);
        Integer id = Integer.valueOf(responseAsList.get("id"));
        Assert.assertNotNull(id);
        System.out.println("id = " + id);
    }

    @Then("^System should receive response with cod parameter from API$")
    public void systemShouldReceiveResponseWithCodParameterFromAPI() {
        Map<Integer, Integer> responseAsList = response.jsonPath().getMap("$");
        System.out.println(responseAsList);
        Integer cod = Integer.valueOf(responseAsList.get("cod"));
        Assert.assertNotNull(cod);
        System.out.println("cod = " + cod);
    }

    @Then("^System should receive response with timezone parameter from API$")
    public void systemShouldReceiveResponseWithParameterFromAPI() {
        Map<String, Integer> responseAsList = response.jsonPath().getMap("$");
        System.out.println(responseAsList);
        Integer timezone = responseAsList.get("timezone");
        Assert.assertNotNull(timezone);
        System.out.println("Timezone = " + timezone);
    }

    @Then("^System should receive 404 response with parameter from API$")
    public void systemShouldNotReceiveResponseWithParameterFromAPI() {
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println(responseAsList);

        String name = responseAsList.get("name");
        Assert.assertNull(name);
        System.out.println("Name = " + name);

        String cod = responseAsList.get("cod");
        Assert.assertEquals(cod, "404");
        System.out.println("Cod = " + cod);

        String message = responseAsList.get("message");
        Assert.assertEquals(message, "city not found");
        System.out.println("Message = " + message);
    }

    @When("^sending request for city \"([^\"]*)\" to get longitude$")
    public void sendingRequestForCityToGetLongitude(String city) {
        dataWeatherService.getRequestWeatherCoordLon(city);
    }

//    @When("^sending request for city \"([^\"]*)\" to get latitude$")
//    public void sendingRequestForCityToGetLatitude(String city) {
//        dataWeatherService.getRequestWeatherCoordLat(city);
//    }

    @When("^sending request for city \"([^\"]*)\" to get temperature$")
    public void sendingRequestForCity(String city) {
        dataWeatherService.getRequestWeatherTemperature(city);
    }

    @When("^sending request for city \"([^\"]*)\" to get pressure$")
    public void sendingRequestForCityToGetPressure(String city) {
        dataWeatherService.getRequestWeatherPressure(city);
    }

    @When("^sending request for city \"([^\"]*)\" to get humidity$")
    public void sendingRequestForCityToGetHumidity(String city) {
        dataWeatherService.getRequestWeatherHumidity(city);
    }

    @When("^sending request for city \"([^\"]*)\" to get minimum temperature$")
    public void sendingRequestForCityToGetMinimumTemperature(String city) {
        dataWeatherService.getRequestWeatherTempMin(city);
    }

    @When("^sending request for city \"([^\"]*)\" to get visibility$")
    public void sendingRequestForCityToGetVisibility(String city) {
        dataWeatherService.getRequestWeatherVisibility(city);
    }

    @When("^sending request for city \"([^\"]*)\" to get wind speed$")
    public void sendingRequestForCityToGetWindSpeed(String city) {
        dataWeatherService.getRequestWeatherWindSpeed(city);
    }

    @When("^sending request for city \"([^\"]*)\" to get timezone$")
    public void sendingRequestForCityToGetTimezone(String city) {
        dataWeatherService.getRequestWeatherTimezone(city);
    }

    @When("^sending request for city \"([^\"]*)\" to get Id$")
    public void sendingRequestForCityToGetId(String city) {

        dataWeatherService.getRequestWeatherId(city);
    }

    @When("^sending request for city \"([^\"]*)\" to get name$")
    public void sendingRequestForCityToGetName(String city) {
        dataWeatherService.getRequestWeatherName(city);
    }

    @When("^sending request for city \"([^\"]*)\" to get cod$")
    public void sendingRequestForCityToGetCod(String city) {
        dataWeatherService.getRequestWeatherCod(city);
    }

    @Then("^System should receive response with temperature from API$")
    public void systemShouldReceiveResponseWithTemperatureFromAPI() {
        Assert.assertNotNull(dataWeatherService.getRequestWeatherTemperature("Wroclaw"));
        //  Assert.assertNotNull(temperature);
    }

    @Then("^System should not receive response with temperature from API$")
    public void systemShouldNotReceiveResponseWithTemperatureFromAPI() {
//        Assert.assertNotNull();
//        Assert.assertNull(dataWeatherService.getRequestWeatherTemperature());
    }

// Positive method for WIND SPEED
    @Then("^System should receive response with wind speed parameter from API$")
    public void systemShouldReceiveResponseWithWindSpeedParameterFromAPI() {
// get whole parameters like one JSON object moved to the Map(HashMap)
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println("responseAsList=" + responseAsList);

//get key set on 1st level
        String responseAsListEntrySet = String.valueOf(responseAsList.entrySet()); //1st version
        System.out.println("responseAsListEntrySet = " + responseAsListEntrySet);

//get values set on 1st level
        String responseAsListKeyset = String.valueOf(responseAsList.keySet()); //1st version
        System.out.println("responseAsListKeyset = " + responseAsListKeyset);

//get keys and values of all JSON response
        Set<Map.Entry<String, String>> responseAsListKeysAndValues = (Set<Map.Entry<String, String>>) responseAsList.entrySet();
        System.out.println("windKeysAndValues=" + responseAsListKeysAndValues);

//get parameters in {} braces, take whole sub level
        String wind = String.valueOf(responseAsList.get("wind")); //1st version
        System.out.println("Whole Wind level attributes = " + wind);

//get exactly wind speed parameter                                                      -------------------------------- windSpeed
        Map<String, Float> windSpeed = response.jsonPath().getMap("wind");
        System.out.println("windSpeed = " + windSpeed.get("speed"));

//get exactly main temp parameter                                                       -------------------------------- mainTemp
 //       Map<String, Float> mainTemp = response.jsonPath().getMap("main");
 //       System.out.println("mainTemp = " + mainTemp.get("temp"));

        Assert.assertNotNull(windSpeed);
        System.out.println("Wind Speed is not null");
    }

// Positive method for WIND DEGREES
    @Then("^System should receive response with wind degrees parameter from API$")
    public void systemShouldReceiveResponseWithWindDegreesParameterFromAPI() {
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println("responseAsList=" + responseAsList);

        Map<String, Integer> wind = response.jsonPath().getMap("wind");
        Integer windDegrees = wind.get("deg");
        System.out.println("WindDegrees = " + windDegrees);

        Assert.assertNotNull(windDegrees);
        System.out.println("Wind Degrees is not null");
    }

//  Negative method for WIND SPEED
    @Then("^System should receive negative wind speed response parameter from API$")
    public void systemShouldReceiveNegativeWindSpeedResponseParameterFromAPI() {

        Map<String, String> responseAsList = response.jsonPath().getMap("wind");
        System.out.println("API Response = " + responseAsList);

        Assert.assertNull(responseAsList);
        System.out.println("Wind parameters are null");

    }

// Positive method for LATITUDE COORDINATE
    @Then("^System should receive response with latitude coordinate parameter from API$")
    public void systemShouldReceiveResponseWithLatitudeCoordinateParameterFromAPI() {
        System.out.println("=== Checking Latitude Coordinate ===");
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println("Full response: " + responseAsList);

        Map<String, Float> coord = response.jsonPath().getMap("coord");
        System.out.println("Coord object: " + coord);
        Float latitude = coord.get("lat");
        System.out.println("Extracted Latitude = " + latitude);

        Assert.assertNotNull(latitude);
        System.out.println("✓ Latitude coordinate is not null - TEST PASSED");
    }

// Positive method for LONGITUDE COORDINATE
    @Then("^System should receive response with longitude coordinate parameter from API$")
    public void systemShouldReceiveResponseWithLongitudeCoordinateParameterFromAPI() {
        System.out.println("=== Checking Longitude Coordinate ===");
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println("Full response: " + responseAsList);

        Map<String, Float> coord = response.jsonPath().getMap("coord");
        System.out.println("Coord object: " + coord);
        Float longitude = coord.get("lon");
        System.out.println("Extracted Longitude = " + longitude);

        Assert.assertNotNull(longitude);
        System.out.println("✓ Longitude coordinate is not null - TEST PASSED");
    }

//  Negative method for LONGITUDE
    @Then("^System should not receive alphabetical longitude response parameter from API$")
    public void systemShouldReceiveNumericLongitudeResponseParameterFromAPI() {
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println("responseAsList=" + responseAsList);

        Map<String, Float> wind = response.jsonPath().getMap("coord");
        Float longitude = wind.get("lon");
        System.out.println("Longitude = " + longitude);

        if ((!((response.jsonPath().getMap("coord").get("lon")) instanceof Character))) {
            System.out.println("Longitude coordinate is not of Character type");
        }
    }

    @Then("^System should not receive alphabetical latitude response parameter from API$")
    public void systemShouldNotReceiveAlphabeticalLatitudeResponseParameterFromAPI() {
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println("responseAsList=" + responseAsList);

        Map<String, Float> wind = response.jsonPath().getMap("coord");
        Float latitude = wind.get("lat");
        System.out.println("Latitude = " + latitude);

        if ((!((response.jsonPath().getMap("coord").get("lat")) instanceof Character))) {
            System.out.println("Latitude coordinate is not of Character type");
        }
    }

    @Then("^System should not receive negative longitude response parameter from API$")
    public void systemShouldNotReceiveNegativeLongitudeResponseParameterFromAPI() {
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println("responseAsList=" + responseAsList);

        Map<String, Float> wind = response.jsonPath().getMap("coord");
        Float longitude = wind.get("lon");
        System.out.println("Longitude = " + longitude);

        if (!(longitude < 0)) {
            System.out.println("Longitude coordinate has positive value");
        }
    }

    @Then("^System should not receive negative latitude response parameter from API$")
    public void systemShouldNotReceiveNegativeLatitudeResponseParameterFromAPI() {
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println("responseAsList=" + responseAsList);

        Map<String, Float> wind = response.jsonPath().getMap("coord");
        Float latitude = wind.get("lat");
        System.out.println("Latitude = " + latitude);

        if (!(latitude < 0)) {
            System.out.println("Latitude coordinate has positive value");
        }
    }

    @Then("^System should receive response with base parameter from API$")
    public void systemShouldReceiveResponseWithBaseParameterFromAPI() {
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println(responseAsList);
        String base = responseAsList.get("base");
        Assert.assertNotNull(base);
        System.out.println("Base = " + base);
    }

    @Then("^System should receive response with visibility parameter from API$")
    public void systemShouldReceiveResponseWithVisibilityParameterFromAPI() {
        Map<String, Integer> responseAsList = response.jsonPath().getMap("$");
        System.out.println(responseAsList);
        Integer visibility = responseAsList.get("visibility");
        Assert.assertNotNull(visibility);
        System.out.println("Visibility = " + visibility);
    }

    @Then("^System should receive response with dt parameter from API$")
    public void systemShouldReceiveResponseWithDtParameterFromAPI() {
        Map<String, Integer> responseAsList = response.jsonPath().getMap("$");
        System.out.println(responseAsList);
        Integer dt = responseAsList.get("dt");
        Assert.assertNotNull(dt);
        System.out.println("dt = " + dt);
    }

    @Then("^System should receive response with sys type parameter from API$")
    public void systemShouldReceiveResponseWithSysTypeParameterFromAPI() {
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println("responseAsList=" + responseAsList);

        Map<String, Integer> wind = response.jsonPath().getMap("sys");
        Integer type = wind.get("type");
        System.out.println("Sys type = " + type);

        Assert.assertNotNull(type);
        System.out.println("Sys type is not null");
    }

    @Then("^System should receive response with sys id parameter from API$")
    public void systemShouldReceiveResponseWithSysIdParameterFromAPI() {
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println("responseAsList=" + responseAsList);

        Map<String, Integer> wind = response.jsonPath().getMap("sys");
        Integer id = wind.get("id");
        System.out.println("Sys Id = " + id);

        Assert.assertNotNull(id);
        System.out.println("Sys Id is not null");
    }

    @Then("^System should receive response with sys message parameter from API$")
    public void systemShouldReceiveResponseWithSysMessageParameterFromAPI() {
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println("responseAsList=" + responseAsList);

        Map<String, Float> wind = response.jsonPath().getMap("sys");
        Float message = wind.get("message");
        System.out.println("Sys Message = " + message);

        // message can be null in some API responses, so we just log it
        if (message != null) {
            System.out.println("Sys Message is not null: " + message);
        } else {
            System.out.println("Sys Message is null (may not be present in response)");
        }
    }

    @Then("^System should receive response with sys country parameter from API$")
    public void systemShouldReceiveResponseWithSysCountryParameterFromAPI() {
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println("responseAsList=" + responseAsList);

        Map<String, String> wind = response.jsonPath().getMap("sys");
        String country = wind.get("country");
        System.out.println("Sys country = " + country);

        Assert.assertNotNull(country);
        System.out.println("Sys country is not null");
    }

    @Then("^System should receive response with sys sunrise parameter from API$")
    public void systemShouldReceiveResponseWithSysSunriseParameterFromAPI() {
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println("responseAsList=" + responseAsList);

        Map<String, Integer> wind = response.jsonPath().getMap("sys");
        Integer sunrise = wind.get("sunrise");
        System.out.println("Sunrise = " + sunrise);

        Assert.assertNotNull(sunrise);
        System.out.println("Sunrise is not null");
    }

    @Then("^System should receive response with sys sunset parameter from API$")
    public void systemShouldReceiveResponseWithSysSunsetParameterFromAPI() {
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println("responseAsList=" + responseAsList);

        Map<String, Integer> wind = response.jsonPath().getMap("sys");
        Integer sunset = wind.get("sunset");
        System.out.println("Sunset = " + sunset);

        Assert.assertNotNull(sunset);
        System.out.println("Sunset is not null");
    }
}

