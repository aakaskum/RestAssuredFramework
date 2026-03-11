package api.test.Test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.apache.logging.log4j.LogManager;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoint;
import api.endpoints.UserEndPointUsingRoutesProperties;
import api.payloads.User;
import io.cucumber.core.logging.Logger;
import io.cucumber.java.Before;
import io.restassured.response.Response;

public class userTestUsrinRoutesProperties {
	
	 Faker faker;
	 User userPayload;	
	 
	 public org.apache.logging.log4j.Logger logger;
	
	
	@BeforeClass
	public void setUpData() {
		
		 faker=  new Faker();
		 userPayload=new User();
		 
		 logger=LogManager.getLogger(this.getClass());
		
		 userPayload.setId(faker.idNumber().hashCode());
		 userPayload.setFirstName(faker.name().firstName());
		 userPayload.setLastName(faker.name().lastName());
		 userPayload.setEmail(faker.internet().emailAddress());
		 userPayload.setPassword(faker.internet().password(5,10));
		 userPayload.setPhone(faker.phoneNumber().cellPhone());
		 userPayload.setUsername(faker.name().username());		 		
		
	}
	
	
	@Test(priority=1)
	public void testPostUser() {
		
		logger.info("*******Creating User**********************");
		
		Response res= UserEndPointUsingRoutesProperties.createtestUserUsinfRoutesProperties(userPayload);
		res.then().log().all();
		
		AssertJUnit.assertEquals(res.getStatusCode(), 200);
		
		logger.info("******* User Created**********************");
		
		
		
	}
	
	@Test(priority=2)
	public void testReadUser() {
		
		Response res=UserEndPointUsingRoutesProperties.getRequestUsingRoutesProperties(userPayload.getUsername());
		res.then().log().body().statusCode(200);
		
		AssertJUnit.assertEquals(res.statusCode(), 200);
		
		String Username = res.jsonPath().getString("username");	
		
		System.out.println(Username);
		
		
	}
	
	@Test(priority=3)
	public void testUpdateUser() {
		
		 userPayload.setId(faker.idNumber().hashCode());
		 userPayload.setFirstName(faker.name().firstName());
		 userPayload.setLastName(faker.name().lastName());
		 userPayload.setEmail(faker.internet().emailAddress());
		 userPayload.setPassword(faker.internet().password(5,10));
		 userPayload.setPhone(faker.phoneNumber().cellPhone());
		 userPayload.setUsername(faker.name().username());	
		
		Response res=UserEndPointUsingRoutesProperties.updateRequestUsingRoutes(userPayload.getUsername(), userPayload);
		res.then().log().body();
		
		String Username = res.jsonPath().getString("username");	
		
		System.out.println(Username);
		
		
		AssertJUnit.assertEquals(res.getStatusCode(), 200);
		
		Response ReadRes=UserEndPointUsingRoutesProperties.getRequestUsingRoutesProperties(userPayload.getUsername());
		ReadRes.then().log().body().statusCode(200);
		
		AssertJUnit.assertEquals(ReadRes.statusCode(), 200);
		
		
	}
	
	@Test(priority=4)
	public void testDeleteUser() {
		
		Response res=UserEndPointUsingRoutesProperties.deleteRequestUsingRoutes(userPayload.getUsername());
		res.then().log().body().statusCode(200);
		
		
	}

}
