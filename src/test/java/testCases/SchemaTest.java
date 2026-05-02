package testCases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;
import routes.Routes;


public class SchemaTest extends BaseClass {

	
	@Test
	public void testProductSchema()
	{
		int productId = configReader.getIntProperty("productId");
		given()
			.pathParam("id", productId)
		.when()
			.get(Routes.Get_Products_BY_ID)
		.then()
			.statusCode(200)
			.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("productSchema.json"))
			.log().body();
	}
	

	@Test
	public void testUsersSchema()
	{
		
		int userId = configReader.getIntProperty("userId");
		
		
		given()
			.pathParam("id", userId)
		.when()
			.get(Routes.Get_User_BY_ID)
		.then()
			.statusCode(200)
			.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("userSchema.json"));
			//.log().body();
	}
	
	
	@Test
	public void testCartSchema()
	{
		int cartId = configReader.getIntProperty("cartId");
		
		
		given()
			.pathParam("id", cartId)
		.when()
			.get(Routes.Get_Carts_BY_Id)
		.then()
			.statusCode(200)
			.body("id", equalTo(cartId))
			.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("cartSchema.json"));
		
		
	}
	
	
}
