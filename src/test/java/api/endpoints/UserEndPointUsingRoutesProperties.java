package api.endpoints;

import java.util.ResourceBundle;

import static io.restassured.RestAssured.*;

import api.payloads.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;



public class UserEndPointUsingRoutesProperties {

	static 	ResourceBundle	getUrl(){
		
		ResourceBundle	routes= ResourceBundle.getBundle("routes"); // Load Property File	
		
		return routes;
	}
	
	
	// Create Post Request
	public static  Response createtestUserUsinfRoutesProperties(User payload) {
		
		String post_URL=getUrl().getString("post_Url");
		
		Response res=
				given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				
				.when()
				.post(post_URL);	
		
		return res;
		
	}
	
	// Create Get Request
	public static Response getRequestUsingRoutesProperties(String userName) {
		
		String get_URL=getUrl().getString("get_Url");

		Response res=
				given().pathParam("username", userName)
				
				.when()
				.get(get_URL);
		
		return res;
	}
	
	
	//Create Post Request
	public static Response updateRequestUsingRoutes(String userName,User userPayload) {
		
		
		String put_URL=getUrl().getString("put_URL");
		
		Response res=
				given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.pathParam("username", userName)
				.body(userPayload)
				
				.when()
				.post(put_URL);		
		
		return res;
	}
	
	// Creating Delete Request
	public static Response deleteRequestUsingRoutes(String userName) {
		
		String delete_URL=getUrl().getString("delete_URL");
		
		Response res=given().pathParam("username",userName)
				
				.when()
				.delete(delete_URL);
		
		
		
	return res;	
		
	}

	
	
	
	
}
