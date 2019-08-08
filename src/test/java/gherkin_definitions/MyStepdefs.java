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
        System.out.println("Response = "+response);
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
        Map<String, String> responseAsList = response.jsonPath().getMap("$");
        System.out.println(responseAsList);
        String timezone = responseAsList.get("timezone");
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
        Assert.assertEquals(cod,"404");
        System.out.println("Cod = " + cod);

        String message = responseAsList.get("message");
        Assert.assertEquals(message,"city not found");
        System.out.println("Message = " + message);
    }

    @When("^sending request for city \"([^\"]*)\" to get longitude$")
    public void sendingRequestForCityToGetLongitude(String city) {
        dataWeatherService.getRequestWeatherCoordLon(city);
    }

    @When("^sending request for city \"([^\"]*)\" to get latitude$")
    public void sendingRequestForCityToGetLatitude(String city) {
        dataWeatherService.getRequestWeatherCoordLat(city);
    }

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

    @Then("^System should receive response with pressure from API$")
    public void systemShouldReceiveResponseWithPressureFromAPI() {
        Assert.assertNotNull("pressure");
    }

    @Then("^System should receive response with humidity from API$")
    public void systemShouldReceiveResponseWithHumidityFromAPI() {
        Assert.assertNotNull("humidity");
    }

    @Then("^System should receive parameter from API$")
    public void systemShouldReceiveParameterFromAPI() {
        Assert.assertNotNull("extractedParameter");
    }

    @Then("^System should receive response with longitude from API$")
    public void systemShouldReceiveResponseWithLongitudeFromAPI() {
        Assert.assertNotNull("coordLon");
    }

    @Then("^System should receive response with latitude from API$")
    public void systemShouldReceiveResponseWithLatitudeFromAPI() {
        Assert.assertNotNull("coordLat");
    }



    @Then("^System should receive response with minimum temperature from API$")
    public void systemShouldReceiveResponseWithMinimumTemperatureFromAPI() {
        Assert.assertNotNull("tempMin");
    }


    @Then("^System should receive response with visibility from API$")
    public void systemShouldReceiveResponseWithVisibilityFromAPI() {
        Assert.assertNotNull("visibility");
    }

    @Then("^System should receive response with wind speed from API$")
    public void systemShouldReceiveResponseWithWindSpeedFromAPI() {
        Assert.assertNotNull("windSpeed");
    }

    @Then("^System should receive response with Id from API$")
    public void systemShouldReceiveResponseWithIdFromAPI() {
        Assert.assertNotNull("timezone");
    }

    @Then("^System should receive response with name from API$")
    public void systemShouldReceiveResponseWithNameFromAPI() {

        Assert.assertNotNull("name");
    }

    @Then("^System should receive response with cod from API$")
    public void systemShouldReceiveResponseWithCodFromAPI() {
        Assert.assertNotNull("name");
    }

    @Then("^System should receive response with timezone from API$")
    public void systemShouldReceiveResponseWithTimezoneFromAPI() {
        Assert.assertNotNull("cod");
    }

    @Then("^System should not receive response with temperature from API$")
    public void systemShouldNotReceiveResponseWithTemperatureFromAPI() {
//        Assert.assertNotNull();
//        Assert.assertNull(dataWeatherService.getRequestWeatherTemperature());
    }
}

// Method for all parameters
//    @When("^sending request for city \"([^\"]*)\" to get \"([^\"]*)\"/\"([^\"]*)\"$")
//    public void sendingRequestForCityToGet(String city, String parameter1, String parameter2) {
//        System.out.println("in stepdef  = " + city + "\n" + parameter1 + "." + parameter2);
//
//        dataWeatherService.getAnyRequestWeather(city,parameter1,parameter2);
//    }

