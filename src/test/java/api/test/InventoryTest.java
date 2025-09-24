package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UsersEndPoints;
import api.payload.Store;
import io.restassured.response.Response;

@Test
public class InventoryTest {
	
	Faker faker;
	Store storePayload;
	@BeforeClass
	public void dataGenerate()
	{
		faker=new Faker();
		storePayload=new Store();
		storePayload.setId(faker.idNumber().hashCode());
		storePayload.setPetId(faker.idNumber().hashCode());
	}
	
	@Test(priority = 1)
	public void addStore()
	{
		Response response=UsersEndPoints.createStore(storePayload);
		response.then().log().all();
	}
	
	
   /*@Test(priority = 2)
	public void inventryget()
	{
		Response response=UsersEndPoints.getinventrydetails();
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}*/
}
