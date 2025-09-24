package api.test;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import api.endpoints.UsersEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class UserTestDD {

	@Test(priority = 1, dataProvider = "userdata", dataProviderClass = DataProviders.class)
	public void testPostUser(String userId, String userName, String userFname, String userLname, String userEmail, String userPass, String userPhone)
	{
		User userPayload=new User();
		userPayload.setId(Integer.parseInt(userId));
		userPayload.setUsername(userName);
		userPayload.setFirstName(userFname);
		userPayload.setLastName(userLname);
		userPayload.setEmail(userEmail);
		userPayload.setPassword(userPass);
		userPayload.setPhone(userPhone);
		
		Response response=UsersEndPoints.createUser(userPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	
	@Test(priority = 2, dataProvider = "usernames", dataProviderClass = DataProviders.class)
	public void testReadUser(String userName)
	{
		Response response=UsersEndPoints.readUser(userName);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority = 3, dataProvider = "usernames", dataProviderClass = DataProviders.class)
	public void testDeleteUser(String userName)
	{
		Response response=UsersEndPoints.deleteUser(userName);
		response.then().and().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}

}
