package stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import java.security.PublicKey;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class Products {

    public int StatusCode;
    public RequestSpecification httpRequest;
    public Response resp;
    public int respCode;
    public ResponseBody respBody;
    public JSONObject requestParams;
    public ResponseBody body;


    @Given("I hit the url of get products api endpoint")
    public void I_hit_the_url_of_get_products_api_endpoint() {

        RestAssured.baseURI = "https://fakestoreapi.com/";
        httpRequest = given();
        requestParams = new JSONObject();





    }

    @When("I pass the url of products in request")
    public void i_pass_the_url_of_products_in_request() {

        httpRequest = given();
        resp = httpRequest.get("products");

    }

    @Then("I receive the response code as {}")
    public void i_receive_the_response_code_as(String i) {
        String is = i.toString();
        respCode = resp.getStatusCode();
        assertEquals(respCode,200);

    }

    @Then("I verify that rate of the first product is {double}")
    public void i_verify_that_rate_of_the_first_product_is(Double double1) {

        respBody = resp.getBody();

        JsonPath jsnpath = resp.jsonPath();
        String ratingValue = jsnpath.getJsonObject("rating[0].rate").toString();
        String valInStr = double1.toString();

        assertEquals(valInStr, ratingValue);

    }


    @And("I pass the request body of product title {}")
    public void iPassTheRequestBodyOfProductTitleProductTitle(String Product) {

        requestParams.put("title",Product);
        requestParams.put("price",13.9);
        requestParams.put("description","some title");
        requestParams.put("image","https://i.pravatar.cc");
        requestParams.put("category","electronic");

        httpRequest.body(requestParams.toJSONString());
        resp = httpRequest.post("products");

        body = resp.getBody();

        System.out.println(resp.getStatusLine());
        System.out.println(body.asString());

    }

    @Then("I receive the response body with id as {int}")
    public void i_receive_the_response_body_with_id_as(Integer int1) {

        String expectedValue = int1.toString();

        JsonPath jsnpath = resp.jsonPath();
        String responseID =  jsnpath.getJsonObject("id").toString();
        System.out.println(resp.getBody().asString());

        assertEquals(expectedValue,responseID);

    }

    @Given("I hit the url of put products api endpoint")
    public void iHitTheUrlOfPutProductsApiEndpoint() {

        RestAssured.baseURI = "https://fakestoreapi.com/";
        requestParams = new JSONObject();

    }

    @When("I pass the url of products in request with {}")
    public void iPassTheUrlOfProductsInRequestWithProductNumber(String productNumber) {

//        RestAssured.baseURI = "https://fakestoreapi.com/";
//        requestParams = new JSONObject();
        httpRequest = RestAssured.given();

        requestParams.put("title","test Product2");
        requestParams.put("price",13.9);
        requestParams.put("description","some title");
        requestParams.put("image","https://i.pravatar.cc");
        requestParams.put("category","electronic");

        httpRequest.body(requestParams.toJSONString());
        resp = httpRequest.put("products/"+productNumber);

        body = resp.getBody();

        JsonPath jsnpath = resp.jsonPath();
        String responseID =  jsnpath.getJsonObject("id").toString();

        System.out.println(resp.getStatusLine());
        System.out.println(body.asString());



    }

    @And("I pass the request body of put api")
    public void iPassTheRequestBodyOfPutApi() {

        resp = httpRequest.post("products");

    }


    @Given("I hit the url of delete products api endpoint")
    public void iHitTheUrlOfDeleteProductsApiEndpoint() {
        // Write code here that turns the phrase above into concrete actions
        RestAssured.baseURI = "https://fakestoreapi.com/";
        requestParams = new JSONObject();
    }

    @When("I pass the url of delete products in request with {}")
    public void iPassTheUrlOfDeleteProductsInRequestWith(String productNumber) {
        // Write code here that turns the phrase above into concrete actions
        httpRequest = RestAssured.given();

        requestParams.put("title","test Product2");
        requestParams.put("price",13.9);
        requestParams.put("description","some title");
        requestParams.put("image","https://i.pravatar.cc");
        requestParams.put("category","electronic");

        httpRequest.body(requestParams.toJSONString());
        resp = httpRequest.delete("products/"+productNumber);

        body = resp.getBody();

        JsonPath jsnpath = resp.jsonPath();
        String responseID =  jsnpath.getJsonObject("id").toString();

        System.out.println(resp.getStatusLine());
        System.out.println(body.asString());
    }

    @Then("I receive the response code in UPDATE as {}")
    public void iReceiveTheResponseCodeInUPDATEAs(String s) {
//        String is = i.toString();
        respCode = resp.getStatusCode();
        assertEquals(respCode,201);

    }
}
