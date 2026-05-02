package testCases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import payloads.Payload;
import pojo.Login;
import routes.Routes;



public class LoginTest extends BaseClass{

	@Test
	public void testInavalidUserLogin()
	{
		Login newLogin = Payload.loginPayload();
		
		given()
			.contentType(ContentType.JSON)
			.body(newLogin)
		.when()
			.post(Routes.Auth_Login)
		.then()
			.statusCode(401)
			.body(equalTo("username or password is incorrect"))
			.log().body();
			
	}
	
	
	@Test
	public void testValidUserLogin()
	{
		
		
		String username = configReader.getProperty("username");
		String password = configReader.getProperty("password");
		Login newLogin = new Login(username,password);
		
		
		given()
			.contentType(ContentType.JSON)
			.body(newLogin)
		.when()
			.post(Routes.Auth_Login)
		.then()
			.statusCode(201)
			.body("token",notNullValue())
			.log().body();
			
	}
	
	
	
}
