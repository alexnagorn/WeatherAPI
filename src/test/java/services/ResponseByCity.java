package services;

import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static net.serenitybdd.rest.SerenityRest.rest;

public class ResponseByCity {

        public static Response getRequestWeatherBody(String city){

            System.out.println("Body of response : ");

            return
            rest()
                    //.config(RestAssured.config().encoderConfig(encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                    .urlEncodingEnabled(false)
                    .given()
                    .filter(new RequestLoggingFilter())
                    .filter(new ResponseLoggingFilter())
                    .baseUri("http://api.openweathermap.org/")
                    .get("data/2.5/weather?q="+city+"&APPID=fcc32f473943db98c975b7c08ed5c318")
                    .then()
                    .contentType(ContentType.JSON)
                    .extract()
                    .response()
            ;
        }
    }
