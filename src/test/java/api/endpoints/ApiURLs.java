package api.endpoints;

public class ApiURLs {

	public static String base_url="https://petstore.swagger.io/v2";
	public static String post_url=base_url+"/user";
	public static String get_url=base_url+"/user/{username}";
	public static String put_url=base_url+"/user/{username}";
	public static String delete_url=base_url+"/user/{username}";
	
	public static String invent_base_url="https://petstore.swagger.io/v2/store";
	public static String get_inventry_url=invent_base_url+"/inventory";
	public static String post_invent_url=invent_base_url+"/order";

}
