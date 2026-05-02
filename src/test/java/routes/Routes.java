package routes;




public class Routes {

	public static final String Base_Url = "https://fakestoreapi.com";
	
	//Products
	
	public static final String Get_All_Products = "/products";
	public static final String Get_Products_BY_ID = "/products/{id}";
	public static final String Get_Products_With_Limit = "/products?limit={limit}";
	public static final String Get_Products_Sorted = "/products?sort={order}";
	public static final String Get_All_Category = "/products/categories";
	public static final String Get_Product_By_Category = "/products/category/{category}";
	public static final String Create_Product = "/products";
	public static final String Update_Product = "/products/{id}";
	public static final String Delete_Product = "/products/{id}";
	
	
	
	//Users
	
	public static final String Get_User_BY_ID = "/users/{id}";
	public static final String Get_All_Users = "/users";
	public static final String Get_Users_With_Limit = "/users?limit={limit}";
	public static final String Get_Users_Sorted = "/users?sort={order}";
	public static final String Create_User = "/users";
	public static final String Update_User = "/users/{id}";
	public static final String Delete_User = "/users/{id}";

	
	//Cart
	
	public static final String Get_All_Carts = "/carts";
	public static final String Get_Carts_BY_Id = "/carts/{id}";
	public static final String Get_Cart_By_DateRange = "/carts?startDate={startdate}&endDate={enddate}";
	public static final String Get_User_Cart = "/carts/user/{userId}";
	public static final String Get_Cart_With_Limit = "/carts?limit={limit}";
	public static final String Get_Cart_Sorted = "/carts?sort={order}";
	public static final String Create_Cart = "/carts";
	public static final String Update_Cart = "/carts/{id}";
	public static final String Delete_Cart = "/carts/{id}";
	
	
	//Login (Auth)
	
	public static final String Auth_Login = "/auth/login";
	
	
	
}
