package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UsersEndPoints;
import api.payload.Store;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class StoreTestDD {



@Test(priority = 1,dataProvider = "storeData", dataProviderClass = DataProviders.class)
public void createStore(String id, String petId, String quantity, String shipDate, String status, String complete)
{
	Store storepayload= new Store();
	storepayload.setId(Integer.parseInt(id));
	storepayload.setPetId(Integer.parseInt(petId));
	storepayload.setQuantity(Integer.parseInt(quantity));
	storepayload.setShipDate(shipDate);
	storepayload.setStatus(status);
	storepayload.setComplete(Boolean.parseBoolean(complete));
	Response response=UsersEndPoints.createStore(storepayload);
	response.then().log().all();
	}

@Test(priority = 2)
public void getStore()
{
	Response response=UsersEndPoints.getinventrydetails();
	response.then().log().all();
	Assert.assertEquals(response.getStatusCode(), 200);
	}

}
