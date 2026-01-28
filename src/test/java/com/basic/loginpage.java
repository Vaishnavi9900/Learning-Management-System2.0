package com.basic;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import com.basic.propertiesUtils;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class loginpage extends propertiesUtils
	{

		static propertiesUtils prop = new propertiesUtils();
		
		@Test
		public static void login() {
			RestAssured.baseURI = prop.geturl();

		    RequestSpecification httpreq = RestAssured.given()
		        .header("Authorization",
		            prop.getbearertoken())
		        .header("Content-Type", "application/json")
		        .header("Accept", "application/json")

		        // 🔑 REQUIRED BUSINESS HEADERS
		        .header("userid", "1583")
		        .header("roleid", "3")
		        .header("departmentid", "2")
		        .header("plantid", "1")
		        .header("origin", "http://172.16.5.90:7799")
		        .header("referer", "http://172.16.5.90:7799/");
			JSONObject reqparams = new JSONObject();

			reqparams.put("loginId", "888888");
			reqparams.put("password", "12");

			httpreq.body(reqparams.toJSONString());
//
			Response response = httpreq.post("/Login/authenticate");
			ResponseBody body = response.getBody();
			System.out.println(response.getStatusLine());
			System.out.println(body.asString());

		}
		
		@Test
		public void loginpageapis() {

		    RestAssured.baseURI = prop.geturl(); // http://172.16.5.90:7797/api

		    RequestSpecification httpreq =
		            RestAssured.given()
		                    .header("Authorization", prop.getbearertoken())
		                    .header("Content-Type", "application/json")
		                    .header("Accept", "application/json")
		                    .header("userid", "1583")
		                    .header("roleid", "3")
		                    .header("departmentid", "2")
		                    .header("plantid", "1");

		    Response response1 = httpreq.get("/loghistory/logout?id=20509");
		    Response response2 = httpreq.get("/Application");
		    Response response3 = httpreq.get("/FeaturePermission/3");
		    Response response4 = httpreq.get("/Dashboard/getpiechartdetails?traineeId=1583&plantId=1");
		    Response response5 = httpreq.get("/loghistory?id=20511");
		    Response response6 = httpreq.get("/Dashboard/getpiechartdetails?traineeId=1583&plantId=1");
		    Response response7 = httpreq.get("/Dashboard/getdashboardByUserId?userId=1583&roleId=3&plantId=1");

		    System.out.println(response1.getStatusLine());
		    System.out.println(response2.getStatusLine());
		    System.out.println(response3.getStatusLine());
		    System.out.println(response4.getStatusLine());
		    System.out.println(response5.getStatusLine());
		    System.out.println(response6.getStatusLine());
		    System.out.println(response7.getStatusLine());
		}

	}
