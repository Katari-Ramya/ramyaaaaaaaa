package com.ninza.hrm.api.genericutility;

import java.io.FileReader;
import java.util.List;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class JsonUtility {

	FileUtility flib = new FileUtility();
	public String getDataFromJsonFile(String key) throws Throwable
	{
		FileReader fr = new FileReader("./configAppData/testdata.json");
		JSONParser parser = new JSONParser();
		Object obj = parser.parse(fr);
		JSONObject map = (JSONObject) obj;
		String data = (String)map.get(key);
		return data;
		
	}
	
	public String getDataOnJsonPath(Response resp , String jsonXpath)
	{
		List<Object> list = JsonPath.read(resp.asString(), jsonXpath);
		return list.get(0).toString();
	}
	
	public String getDataOnXmlXpath(Response resp, String xmlXpath)
	{
		return resp.xmlPath().get(xmlXpath);
	}
	
	public boolean verifyDataOnJsonPath(Response resp, String jsonXpath, String expectedData)
	{
		List<String> list = JsonPath.read(resp.asString(), jsonXpath);
		boolean flag = false;
		for(String str:list)
		{
		if(str.equals(expectedData))
		{
			flag = true;
			System.out.println(expectedData+" is available == PASS");
		}
		else
		{
			System.out.println(expectedData+" is not available == FAIL");
		}
		}
		return flag;
	}
	
	public String getAccessToken() throws Throwable
	{
		Response resp = given()
				.formParam("client_id", flib.getDataFromPropertiesFile("ClientID"))
				.formParam("client_secret", flib.getDataFromPropertiesFile("ClientSecret"))
				.formParam("grant_type", "client_credentials")
				.when()
				.post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
			
			resp.then()
			.log().all();
			
			
			//capture the token from response
			String token = resp.jsonPath().get("access_token");
			return token;
	}

}
