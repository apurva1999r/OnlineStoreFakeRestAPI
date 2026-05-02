package payloads;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

import com.github.javafaker.Faker;

import pojo.Address;
import pojo.Cart;
import pojo.CartProduct;
import pojo.Login;
import pojo.Name;
import pojo.Product;
import pojo.Users;
import pojo.geoLocation;

public class Payload {

	private static final Faker faker = new Faker();
	private static final String categories[] = {"electronics","furniture","clothing","books","beauty"};
	private static final Random random = new Random();
	
	
	//Product
	public static Product productPayload()
	{
		String name = faker.commerce().productName();
		double price = Double.parseDouble(faker.commerce().price());  //here price is in string so we converted it to double as per requirement
		String description = faker.lorem().sentence();
		String imageUrl = "https://i.pravatar.cc/100";
		String category = categories[random.nextInt(categories.length)];
		
		new Product(name,price,description,imageUrl,category);
		return new Product(name,price,description,imageUrl,category);
		
	}
	
	
	//Users
	public static Users userPayload()
	{
		String firstName = faker.name().firstName();
		String lastName = faker.name().lastName();
		Name name = new Name(firstName,lastName);
		
		String lat = faker.address().latitude();
		String lng = faker.address().longitude();
		geoLocation geolocation = new geoLocation(lat,lng);
		
		
		String city = faker.address().city();
		String street = faker.address().streetName();
		int number = random.nextInt(100);
		String zipcode = faker.address().zipCode();
		Address address = new Address(city,street,number,zipcode,geolocation);
		
		
		String email = faker.internet().emailAddress();
		String userName = faker.name().username();
		String password = faker.internet().password();
		String phoneNumber = faker.phoneNumber().cellPhone();
		
		Users user = new Users(email,userName,password,name,address,phoneNumber);
		return user;
		
	}		
		//Cart
		public static Cart cartPayload(int userId)  // here we have to pass userId as cart will be created by users only
		{
			List<CartProduct> products = new ArrayList<>();
			
			int productId = random.nextInt(100);
			int quantity = random.nextInt(10) + 1;
			
			CartProduct cartProduct = new CartProduct(productId,quantity);
			products.add(cartProduct);
			
			return new Cart(userId, new Date(), products);
			
		}
		
		
		//Login
		public static Login loginPayload()
		{
			
			String username = faker.name().username();
			String password = faker.internet().password();
			
			
			Login login = new Login(username,password);
			return login;
			
		}
		
	
	
	
}
