import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class swagger {

    @Test
    public void createPetTest(){
        String body = """

  {
  "id": 90001,
   "name": "Doggo",
   "status": "available"
   }
   """;
        given()
                .log().all()
                .baseUri("https://petstore.swagger.io/v2")
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/pet")
                .then()
                .log().all()
                .statusCode(200)
                .body("name", equalTo("Doggo"))
                .body("status", equalTo("available"));

    }
}
