package testCases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.response.Response;
import payloads.Payload;
import pojo.Product;
import routes.Routes;



public class ProductTest extends BaseClass {

	
	
	//Test to retrieve all products
	@Test
	public void testGetAllProducts()
	{
		
		given()
		.when()
			.get(Routes.Get_All_Products)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0));
			//.log().body();
	}
	
	
	@Test
	public void testGetProductsByID()
	{
		int productId = configReader.getIntProperty("productId");
		given()
			.pathParam("id", productId)
		.when()
			.get(Routes.Get_Products_BY_ID)
		.then()
			.statusCode(200)
			.log().body();
	}
	
	@Test
	public void testGetLimitedProducts()
	{
		
		given()
			.pathParam("limit", 3)  ///we are sending it as path instead of queryparam because in base uri it already has /products?limit={limit}
		.when()
			.get(Routes.Get_Products_With_Limit)
		.then()
			.statusCode(200)
			.body("size()", equalTo(3))
			.log().body();
	}
	
	
	@Test
	public void testGetSortedProductsDesc()
	{
		
		Response response = given()
			.pathParam("order", "desc")
		.when()
			.get(Routes.Get_Products_Sorted)
		.then()
			.statusCode(200)
			.extract().response();
		
		List<Integer> productId = response.jsonPath().getList("id",Integer.class);
		
		//implemented below method in BaseClass as it can be reused
		assertThat(isSortedDescending(productId),is(true));
	}
	
	
	@Test
	public void testGetSortedProductsAsc()
	{
		
		Response response = given()
			.pathParam("order", "asc")
		.when()
			.get(Routes.Get_Products_Sorted)
		.then()
			.statusCode(200)
			.extract().response();
		
		List<Integer> productId = response.jsonPath().getList("id",Integer.class);
		
		//implemented below method in BaseClass as it can be reused
		assertThat(isSortedAscending(productId),is(true));
	}
	
	
	@Test
	public void testGetAllCategory()
	{
		
		given()
		.when()
			.get(Routes.Get_All_Category)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.log().body();
	}
	

	
	@Test
	public void testGetProductByCategory()
	{
		
		given()
		.pathParam("category", "electronics")
		.when()
			.get(Routes.Get_Product_By_Category)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0))
			.body("category", everyItem(notNullValue()))
			.body("category", everyItem(equalTo("electronics")));
			
	}
	
	
	@Test
	public void testAddNewProduct()
	{
		Product newProduct = Payload.productPayload();
		
		int productId = given()
			.contentType("application/json") // serialization
			.body(newProduct)
		.when()
			.post(Routes.Create_Product)
		.then()
			.statusCode(201)
			.log().body()
			.body("id", notNullValue())
			.body("title", equalTo(newProduct.getTitle()))
			.extract().response().jsonPath().getInt("id");
			System.out.println(productId);
	}
	
	@Test
	public void testUpdateProduct()
	{
		int productId = configReader.getIntProperty("productId");
		Product updatedPayload = Payload.productPayload();
		
		
		 given()
		 	.pathParam("id", productId)
		 	.contentType("application/json")  // serialization
			.body(updatedPayload)
		.when()
			.put(Routes.Update_Product)
		.then()
			.statusCode(200)
			.log().body()
			.body("title", equalTo(updatedPayload.getTitle()));		
	}
	
	@Test
	public void testDeleteProduct()
	{
		int productId = configReader.getIntProperty("productId");
			
		 given()
		 	.pathParam("id", productId)
		.when()
			.delete(Routes.Delete_Product)
		.then()
			.statusCode(200);	
	}
	
}
