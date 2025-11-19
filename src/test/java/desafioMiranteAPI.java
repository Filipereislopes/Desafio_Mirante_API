import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import static io.restassured.RestAssured.given;


public class desafioMiranteAPI extends urlBaseTestAPI {

    @Test
    public void CT_001_ListName() throws FileNotFoundException {

        PrintStream fileOutPutStream = new PrintStream(new FileOutputStream("evidencia-teste.log"));

        Response response =
        given()
                .filter(new RequestLoggingFilter(fileOutPutStream))
                .filter(new ResponseLoggingFilter(fileOutPutStream))
        .when()
                .get()
        .then()
                .statusCode(200) // validação status code
                .extract().response();

        System.out.println("--- JSON COMPLETO ---");
        response.prettyPrint();
        String nome = response.path("data.list.name"); // elemento que quero pegar no body do JSON
        System.out.println("\n--- DADO EXTRAÍDO ---");
        System.out.println("Name: " + nome);
        System.out.println("Evidência gerada no arquivo 'evidencia-teste.log'");
    }

}
