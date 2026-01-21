import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Test;


import static io.restassured.RestAssured.given;


public class RestAssuredTest {
    @Test
    public void test() {
        given()

                .contentType(ContentType.JSON)

                .body("""

{

"id": 1,

"title": "Updated title",

"body": "Updated body",

"userId": 1

}

""")

                .when()

                .put("https://jsonplaceholder.typicode.com/posts/1")

                .then()
                .log().all()
                .statusCode(200);

    }
}