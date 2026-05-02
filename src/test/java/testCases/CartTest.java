package testCases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.lessThanOrEqualTo;
import static org.hamcrest.Matchers.notNullValue;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;
import pojo.Cart;
import routes.Routes;



public class CartTest extends BaseClass{


	@Test
	public void testGetAllCarts()
	{
		
		given()
		.when()
			.get(Routes.Get_All_Carts)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0));
			//.log().body();
	}
	
	
	@Test
	public void testGetUserCart()
	{
		int userId = configReader.getIntProperty("userId");
		
		
		given()
			.pathParam("userId", userId)
		.when()
			.get(Routes.Get_User_Cart)
		.then()
			.statusCode(200)
			.body("userId", everyItem(equalTo(userId)));
		
		
	}
	
	
	@Test
	public void testGetCartByLimit()
	{
		
		given()
			.pathParam("limit", 3)
		.when()
			.get(Routes.Get_Cart_With_Limit)
		.then()
			.statusCode(200)
			.body("size()", lessThanOrEqualTo(3));
	}
	
	@Test
	public void testGetCartSortDesc()
	{
		
		Response response = given()
			.pathParam("order", "desc")
		.when()
			.get(Routes.Get_Cart_Sorted)
		.then()
			.statusCode(200)
			.extract().response();
		
		List<Integer> userIds = response.jsonPath().getList("id",Integer.class);
		assertThat(isSortedDescending(userIds),is(true));
		
	}
	
	
	@Test
	public void testGetCartSortAsc()
	{
		
		Response response = given()
			.pathParam("order", "asc")
		.when()
			.get(Routes.Get_Cart_Sorted)
		.then()
			.statusCode(200)
			.extract().response();
		
		List<Integer> userIds = response.jsonPath().getList("id",Integer.class);
		assertThat(isSortedAscending(userIds),is(true));
		
	}
	
	@Test
	public void testCreateCart()
	{
		
		Cart newCart = Payload.cartPayload(1);
		
		given()
			.contentType(ContentType.JSON)
			.body(newCart)
		.when()
			.post(Routes.Create_Cart)
		.then()
			.statusCode(201)
			.body("id", notNullValue())
			.body("products.size()", greaterThan(0));
	
		
	}
	
	@Test
	public void testUpdateCart()
	{
		int userId = configReader.getIntProperty("userId");
		int cartId = configReader.getIntProperty("cartId");
		Cart updateCart = Payload.cartPayload(userId);
		
		given()
			.pathParam("id", cartId)
			.contentType(ContentType.JSON)
			.body(updateCart)
		.when()
			.put(Routes.Update_Cart)
		.then()
			.statusCode(200)
			.body("id", equalTo(cartId))
			.body("userId", notNullValue())
			.body("products.size()", equalTo(1));
	
		
	}
	
	@Test
	public void testDeleteCart()
	{
		
		int cartId = configReader.getIntProperty("cartId");
	
		
		given()
			.pathParam("id", cartId)
		.when()
			.delete(Routes.Delete_Cart)
		.then()
			.statusCode(200);
	
		
	}
	
}
