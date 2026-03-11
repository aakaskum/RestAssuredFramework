package api.endpoints;


import static io.restassured.RestAssured.*;

import api.payloads.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

//userEndPoint.java
//created for CRUD Operations Like create update delete and read operations 
//creating createUser and ReadUserMethods

public class UserEndPoint {

	public static Response createUser(User payload){

		Response Res = given().contentType(ContentType.JSON).accept(ContentType.JSON).body(payload)

				.when().post(Routes.post_URL);

		return Res;
	}

	public static Response readUser(String userName) {

		Response res = given().pathParam("username", userName)

				.when().get(Routes.get_Url);

		return res;

	}

	public static Response updateUser(String userName, User payload){

		Response Res = given().contentType(ContentType.JSON).accept(ContentType.JSON).pathParam("username", userName)
				.body(payload)

				.when().put(Routes.update_URL);

		return Res;
	}

	public static Response deleteUser(String userName) {

		Response res = given().pathParam("username", userName)

				.when().delete(Routes.delete_URl);

		return res;

	}

}
