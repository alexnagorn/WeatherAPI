package services;

import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;

import static net.serenitybdd.rest.SerenityRest.rest;

public class DataWeatherService {

    public float getRequestWeatherCoordLon(String city) {

        System.out.println(city);

        float coordLon;

        coordLon =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .filter(new RequestLoggingFilter())
                        .filter(new ResponseLoggingFilter())
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("coord.lon")
        ;

        System.out.println("----------------------------------------------------------------------------\n"
                +"Coordinates longitude is " + coordLon +"\n"
                +"----------------------------------------------------------------------------");

        return coordLon;
    }

    public Float getRequestWeatherTemperature(String city) {


        System.out.println(city);

        Float temperature;

        temperature =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .filter(new RequestLoggingFilter())
                        .filter(new ResponseLoggingFilter())
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("main.temp")
        ;

        double temperatureCelsius;
        temperatureCelsius = Math.round(temperature - 273.15);
        System.out.println("----------------------------------------------------------------------------\n"
                          +"Temperature is " + temperature +" degrees Kelvin that equals to " + temperatureCelsius +" by Celsius\n"
                          +"----------------------------------------------------------------------------");
        return temperature;
}

    public int getRequestWeatherPressure(String city) {


        System.out.println(city);

        int pressure;

        pressure =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .filter(new RequestLoggingFilter())
                        .filter(new ResponseLoggingFilter())
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("main.pressure")
        ;

        System.out.println("----------------------------------------------------------------------------\n"
                +"Pressure is " + pressure +"\n"
                +"----------------------------------------------------------------------------");
        return pressure;
    }

    public int getRequestWeatherHumidity(String city) {


        System.out.println(city);

        int humidity;

        humidity =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .filter(new RequestLoggingFilter())
                        .filter(new ResponseLoggingFilter())
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("main.humidity")
        ;

        System.out.println("----------------------------------------------------------------------------\n"
                +"Humidity is " + humidity +"\n"
                +"----------------------------------------------------------------------------");

        return humidity;
    }

    public float getRequestWeatherTempMin(String city) {


        System.out.println(city);

        float tempMin;

        tempMin =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .filter(new RequestLoggingFilter())
                        .filter(new ResponseLoggingFilter())
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("main.temp_min")
        ;

        float temperatureCelsius = Math.round(tempMin - 273.15);

        System.out.println("----------------------------------------------------------------------------\n"
                +"Minimal temperature is " + tempMin +" degrees Kelvin that equals to " + temperatureCelsius +" by Celsius\n"
                +"----------------------------------------------------------------------------");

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


        System.out.println(city);

        int visibility;

        visibility =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .filter(new RequestLoggingFilter())
                        .filter(new ResponseLoggingFilter())
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("visibility")
        ;

        System.out.println("----------------------------------------------------------------------------\n"
                +"Visibility is " + visibility +"\n"
                +"----------------------------------------------------------------------------");

        return visibility;
    }

    public float getRequestWeatherWindSpeed(String city) {


        System.out.println(city);

        float windSpeed;

        windSpeed =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .filter(new RequestLoggingFilter())
                        .filter(new ResponseLoggingFilter())
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("wind.speed")
        ;

        System.out.println("----------------------------------------------------------------------------\n"
                +"Wind speed is " + windSpeed +"\n"
                +"----------------------------------------------------------------------------");

        return windSpeed;
    }

    public int getRequestWeatherCloudsAll(String city) {


        System.out.println(city);

        int cloudsAll;

        cloudsAll =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .filter(new RequestLoggingFilter())
                        .filter(new ResponseLoggingFilter())
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("clouds.all")
        ;

        System.out.println("----------------------------------------------------------------------------\n"
                +"Clouds all equals to " + cloudsAll +"\n"
                +"----------------------------------------------------------------------------");

        return cloudsAll;
    }

    public int getRequestWeatherId(String city) {


        System.out.println(city);

        int id;

        id =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .filter(new RequestLoggingFilter())
                        .filter(new ResponseLoggingFilter())
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("id")
        ;

        System.out.println("----------------------------------------------------------------------------\n"
                +"Id is " + id +"\n"
                +"----------------------------------------------------------------------------");

        return id;
    }

    public String getRequestWeatherName(String city) {


        System.out.println(city);

        String name = "0";
        System.out.println("step name before =" + name);
        name =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .filter(new RequestLoggingFilter())
                        .filter(new ResponseLoggingFilter())
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("name")
        ;

        System.out.println("step name after =" + name);

        System.out.println("----------------------------------------------------------------------------\n"
                +"Name is " + name +"\n"
                +"----------------------------------------------------------------------------");

        return name;
    }

    public int getRequestWeatherTimezone(String city) {


        System.out.println(city);

        int timezone;

        timezone =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .filter(new RequestLoggingFilter())
                        .filter(new ResponseLoggingFilter())
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("timezone")
        ;

        System.out.println("----------------------------------------------------------------------------\n"
                +"Timezone is " + timezone +"\n"
                +"----------------------------------------------------------------------------");

        return timezone;
    }

    public int getRequestWeatherCod(String city) {


        System.out.println(city);

        int cod;

        cod =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .filter(new RequestLoggingFilter())
                        .filter(new ResponseLoggingFilter())
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q=" + city + "&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("cod")
        ;

        System.out.println("----------------------------------------------------------------------------\n"
                + "Cod is " + cod + "\n"
                + "----------------------------------------------------------------------------");

        return cod;
    }

    public int getRequestWeatherCoordLat(String city) {


        System.out.println(city);

        int coordLat;

        coordLat =
                rest()
                        //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                        .urlEncodingEnabled(false)
                        .given()
                        .filter(new RequestLoggingFilter())
                        .filter(new ResponseLoggingFilter())
                        .baseUri("http://api.openweathermap.org/")
                        .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                        .then()
                        .extract()
                        .path("coord.lat")
        ;

        System.out.println("----------------------------------------------------------------------------\n"
                +"Coordinates latitude is " + coordLat +"\n"
                +"----------------------------------------------------------------------------");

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


