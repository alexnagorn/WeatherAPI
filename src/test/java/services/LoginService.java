package services;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.Test;

import static net.serenitybdd.rest.SerenityRest.given;

public class LoginService {

    @Test
    public void login() {

//------First version
//      RestAssured
//              .when()
//                  .get("http://api.openweathermap.org/data/2.5/weather?q=Wroclaw&APPID=fcc32f473943db98c975b7c08ed5c318")
//              .then()
//                  .assertThat()
//                  .statusCode(200);

//----- Second version
        RestAssured.baseURI = "http://api.openweathermap.org";

        given()
            .urlEncodingEnabled(true)
            .param("q", "Wroclaw")
            .param("APPID", "fcc32f473943db98c975b7c08ed5c318")
            .header("Accept", ContentType.JSON.getAcceptHeader())
            .get("/data/2.5/weather")
        .then()
            .statusCode(200);
    }
}
