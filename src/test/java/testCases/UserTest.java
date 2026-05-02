package testCases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.response.Response;
import payloads.Payload;
import pojo.Users;
import routes.Routes;


public class UserTest extends BaseClass{

	
		@Test
		public void testGetAllUsers()
		{
			
			given()
			.when()
				.get(Routes.Get_All_Users)
			.then()
				.statusCode(200)
				.body("size()", greaterThan(0));
				//.log().body();
		}
		

		@Test
		public void testGetUsersById()
		{
			
			int userId = configReader.getIntProperty("userId");
			
			
			given()
				.pathParam("id", userId)
			.when()
				.get(Routes.Get_User_BY_ID)
			.then()
				.statusCode(200);
				//.log().body();
		}
		

		@Test
		public void testGetUsersWithLimit()
		{
			
		given()
				.pathParam("limit", 5)
			.when()
				.get(Routes.Get_Users_With_Limit)
			.then()
				.statusCode(200)
				.log().body();
		}
		
		@Test
		public void testGetUsersSortDesc()
		{
			
			Response response = given()
				.pathParam("order", "desc")
			.when()
				.get(Routes.Get_Users_Sorted)
			.then()
				.statusCode(200)
				.extract().response();
			
			List<Integer> userIds = response.jsonPath().getList("id",Integer.class);
			
			assertThat(isSortedDescending(userIds),is(true));
			
		}

		
		@Test
		public void testGetUsersSortAsc()
		{
			
			Response response = given()
				.pathParam("order", "asc")
			.when()
				.get(Routes.Get_Users_Sorted)
			.then()
				.statusCode(200)
				.extract().response();
			
			List<Integer> userIds = response.jsonPath().getList("id",Integer.class);
			
			assertThat(isSortedAscending(userIds),is(true));
			
		}
		
		
		@Test
		public void testCreateNewUser()
		{
		
			Users newUser = Payload.userPayload();
			
			given()
				.contentType("application/json")
				.body(newUser)
			.when()
				.post(Routes.Create_User)
			.then()
				.statusCode(201)
				.body("id", notNullValue());
	
			
		}
		
		
		@Test
		public void testUpdateUser()
		{
			int userId = configReader.getIntProperty("userId");
			Users updateUserPayload = Payload.userPayload();
			
			given()
				.contentType("application/json")
				.pathParam("id",userId)
				.body(updateUserPayload)
			.when()
				.put(Routes.Update_User)
			.then()
				.statusCode(200)
				.body("username", equalTo(updateUserPayload.getUsername()));
			
		}
		
		
		@Test
		public void testDeletUser()
		{
			int userId = configReader.getIntProperty("userId");
			
			given()
				.pathParam("id",userId)
			.when()
				.delete(Routes.Delete_User)
			.then()
				.statusCode(200);

		}
		
		
		
}
