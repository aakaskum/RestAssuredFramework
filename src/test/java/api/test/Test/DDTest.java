package api.test.Test;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoint;
import api.payloads.User;
import io.restassured.response.Response;

public class DDTest {
	
	
	@Test(priority=1 , dataProvider="Data", dataProviderClass=api.Utilities.DataProviders.class)
	public void testPostUser(String fname,String lname, String email, String id, String uname, String pwd) {
		
		User userpayload= new User();
		
		
		userpayload.setFirstName(fname);
		userpayload.setLastName(lname);
		userpayload.setEmail(email);
		userpayload.setId(Integer.parseInt(id));
		userpayload.setUsername(uname);
		userpayload.setPassword(pwd);
		
		
		Response res=UserEndPoint.createUser(userpayload);
			res.then().log().all();
			
			AssertJUnit.assertEquals(res.getStatusCode(),200);
	
	}
	
	
	@Test(priority=2 ,dataProvider="UserNames", dataProviderClass=api.Utilities.DataProviders.class)
	public void testDeleteUserBuName(String uname)
	{
		
		Response res=UserEndPoint.deleteUser(uname);
		AssertJUnit.assertEquals(res.getStatusCode(),200);
		
		
		
	}
}
