package testCases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import java.util.Map;

import org.testng.annotations.Test;

import pojo.Product;
import routes.Routes;


public class ProductDataDrivenTest extends BaseClass {

	

	@Test(dataProvider = "jsonDataProvider" , dataProviderClass = utils.DataProviders.class)
	public void testAddNewProduct(Map<String,String> data)
	{
		String title = data.get("title");
		double price = Double.parseDouble(data.get("price"));
		String description = data.get("description");
		String image = data.get("image");
		String category = data.get("category");
		
		
		Product newProduct = new Product(title,price,description,image,category);
		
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
		
			
		given()
			.pathParam("id", productId)
		.when()
			.delete(Routes.Delete_Product)
		.then()
			.statusCode(200);
		
	}
	
	
}
