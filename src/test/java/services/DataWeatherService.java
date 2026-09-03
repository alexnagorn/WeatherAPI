package services;

import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;

import static net.serenitybdd.rest.SerenityRest.rest;

public class DataWeatherService {

    public float getRequestWeatherCoordLon(String city) {

        System.out.println("=== Getting Longitude for: " + city + " ===");

        float coordLon;

        coordLon =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("coord.lon")
        ;

        System.out.println("✓ Extracted Longitude: " + coordLon);

        return coordLon;
    }

    public Float getRequestWeatherTemperature(String city) {

        Float temperature;

        temperature =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("main.temp")
        ;

        if (temperature != null) {
            double temperatureCelsius;
            temperatureCelsius = Math.round(temperature - 273.15);
            System.out.println("✓ Extracted Temperature: " + temperature + " K (" + temperatureCelsius + " °C)");
        } else {
            System.out.println("✗ Temperature is null (city not found)");
        }
        return temperature;
}

    public int getRequestWeatherPressure(String city) {

        int pressure;

        pressure =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("main.pressure")
        ;

        System.out.println("✓ Extracted Pressure: " + pressure);
        return pressure;
    }

    public int getRequestWeatherHumidity(String city) {

        int humidity;

        humidity =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("main.humidity")
        ;

        System.out.println("✓ Extracted Humidity: " + humidity);
        return humidity;
    }

    public float getRequestWeatherTempMin(String city) {

        float tempMin;

        tempMin =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("main.temp_min")
        ;

        float temperatureCelsius = Math.round(tempMin - 273.15);
        System.out.println("✓ Extracted Min Temperature: " + tempMin + " K (" + temperatureCelsius + " °C)");

        return tempMin;
    }

//    public Response getRequestWeatherTempMax(String city) {
//
//        System.out.println(city);
//
//        Response tempMax;
//
////        tempMax =
////                rest()
////                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
////                        .urlEncodingEnabled(false)
////                        .given()
////                        .filter(new RequestLoggingFilter())
////                        .filter(new ResponseLoggingFilter())
////                        .baseUri("http://api.openweathermap.org/")
////                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
////                        .then()
////                        .extract()
////                        .path("main.temp_max")
////        ;
//
//
//
//
//      //  float temperatureCelsius = Math.round(tempMax - 273.15);
//
//        System.out.println("----------------------------------------------------------------------------\n"
//                +"Maximal temperature is " + tempMax +" degrees Kelvin that equals to \n"
//                +"----------------------------------------------------------------------------");
//
//        return tempMax;
//    }

    public int getRequestWeatherVisibility(String city) {

        int visibility;

        visibility =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("visibility")
        ;

        System.out.println("✓ Extracted Visibility: " + visibility);
        return visibility;
    }

    public float getRequestWeatherWindSpeed(String city) {

        float windSpeed;

        windSpeed =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("wind.speed")
        ;

        System.out.println("✓ Extracted Wind Speed: " + windSpeed);
        return windSpeed;
    }

    public int getRequestWeatherCloudsAll(String city) {

        int cloudsAll;

        cloudsAll =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("clouds.all")
        ;

        System.out.println("✓ Extracted Clouds: " + cloudsAll);
        return cloudsAll;
    }

    public int getRequestWeatherId(String city) {

        int id;

        id =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("id")
        ;

        System.out.println("✓ Extracted ID: " + id);
        return id;
    }

    public String getRequestWeatherName(String city) {

        String name =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("name")
        ;

        System.out.println("✓ Extracted Name: " + name);
        return name;
    }

    public int getRequestWeatherTimezone(String city) {

        int timezone;

        timezone =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("timezone")
        ;

        System.out.println("✓ Extracted Timezone: " + timezone);
        return timezone;
    }

    public int getRequestWeatherCod(String city) {

        int cod;

        cod =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q=" + city + "&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("cod")
        ;

        System.out.println("✓ Extracted COD: " + cod);
        return cod;
    }

    public int getRequestWeatherCoordLat(String city) {

        int coordLat;

        coordLat =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("coord.lat")
        ;

        System.out.println("✓ Extracted Latitude: " + coordLat);
        return coordLat;
    }

}

// Method for all parameters
//    public String getAnyRequestWeather(String city, String parameter1, String parameter2) {
//
//
//        System.out.println("in step  = " + city + "\n" + parameter1 + "." + parameter2);
//
//        String extractedParameter = "0";
//        String pathlink = "'" + parameter1 + "." + parameter2 + "'";
//
//        System.out.println("extractedParameter before="+ extractedParameter +" / pathlink before=   "+pathlink);
//
//        extractedParameter =
//                rest()
//                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
//                        .urlEncodingEnabled(false)
//                        .given()
//                        .filter(new RequestLoggingFilter())
//                        .filter(new ResponseLoggingFilter())
//                        .baseUri("http://api.openweathermap.org/")
//                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
//                        .then()
//                        .extract()
//                        .path(pathlink)
//        ;
//
//
//        System.out.println("\n"
//                            + parameter1 + "." + parameter2 + " = " + extractedParameter +"\n"
//                            +"\n");
//
//        return extractedParameter;
//    }




//public List<WheatherResponse> getResponseBody() {
//return Arrays.asList(response.getBody().as(WheatherResponse.class));

//#  API response :
//        #  {
//        #  "coord": {
//        #           "lon": 13.39,
//        #           "lat": 52.52
//        #            },
//        #  "weather": [
//        #               {
//        #                "id": 800,
//        #                "main": "Clear",
//        #                "description": "clear sky",
//        #                "icon": "01d"
//        #                }
//        #             ],
//        #  "base": "stations",
//        #  "main": {
//+        #             "temp": 297.52,
//+        #             "pressure": 1010,
//        #             "humidity": 47,
//        #             "temp_min": 295.93,
//        #             "temp_max": 299.26
//        #           },
//        #  "visibility": 10000,
//        #  "wind":   {
//        #             "speed": 2.6,
//        #             "deg": 170
//        #            },
//        #   "clouds": {
//        #             "all": 0
//        #            },
//        #  "dt": 1565022593,
//        #  "sys": {
//        #             "type": 1,
//        #             "id": 1275,
//        #             "message": 0.0084,
//        #             "country": "DE",
//        #             "sunrise": 1564975910,
//        #             "sunset": 1565031185
//        #         },
//        #  "timezone": 7200,
//        #  "id": 2950159,
//        #  "name": "Berlin",
//        #  "cod": 200
//        #  }


