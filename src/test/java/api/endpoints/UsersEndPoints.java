package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payload.Store;
import api.payload.User;
import freemarker.core.ReturnInstruction.Return;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UsersEndPoints {

	public static Response createUser(User payload)
			{
		
		Response response=given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				
				.when()
				.post(ApiURLs.post_url);
		return response;
		}
	public static Response readUser(String userName)
	{
		Response response=given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.pathParam("username", userName)
				
				.when()
				.get(ApiURLs.get_url);
		return response;
				
		
	}
	
	public static Response updateUser(String userName, User payload)
	{
		Response response=given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				.pathParam("username", userName)
				
				.when()
				.put(ApiURLs.put_url);
		return response;
	}
	
	public static Response deleteUser(String userName)
	{
		Response response=given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.pathParam("username", userName)
				
				.when()
				.delete(ApiURLs.delete_url);
		return response;
	}
	
	public static Response getinventrydetails()
	{
	 Response response=given()
			.accept(ContentType.JSON)
			.when()
			.get(ApiURLs.get_inventry_url);
	return response;
	}
	
	public static Response createStore(Store payload)
	{
		Response response=given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payload)
		
		.when()
		.post(ApiURLs.post_invent_url);
		return response;
	}
}
