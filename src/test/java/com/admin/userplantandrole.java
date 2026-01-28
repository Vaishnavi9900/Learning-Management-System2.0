package com.admin;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.basic.ExtentTestNGListener;
import com.basic.TokenManager;
import com.basic.propertiesUtils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;


@Listeners(ExtentTestNGListener.class)
public class userplantandrole extends propertiesUtils
	{
		propertiesUtils prop = new propertiesUtils();
		
		@Test
		public void plantroleassignment() {
			

			ExtentTest test = ExtentTestNGListener.getTest();
		    test.info("Starting SMTP Settings Update API");
		    if (test == null) {
		        throw new IllegalStateException(
		            "ExtentTest is null. Check if ExtentTestNGListener is registered.");
		    }
				
				RestAssured.baseURI = prop.geturl();

			    RequestSpecification httpreq = RestAssured.given()
			    		.header("Authorization", "Bearer " + TokenManager.getToken())
			        .header("Content-Type", "application/json")
			        .header("Accept", "application/json")

			        // 🔑 REQUIRED BUSINESS HEADERS
			        .header("userid", "1583")
			        .header("roleid", "3")
			        .header("departmentid", "2")
			        .header("plantid", "1")
			        .header("origin", "http://172.16.5.90:7799")
			        .header("referer", "http://172.16.5.90:7799/");
			 
			    // ✅ STEP 1: CREATE OBJECT
			    JSONObject reqparams = new JSONObject();
			    reqparams.put("id", 0);
			    reqparams.put("userId", 1849);
			    reqparams.put("plantId", 1);
			    reqparams.put("plantName", "Corporate");
			    reqparams.put("applicationId", 1);
			    reqparams.put("roleId", 4);
			    reqparams.put("roleName", "Trainee");
			    reqparams.put("createdById", 1583);
			    reqparams.put("isBasePlant", true);
			    reqparams.put("isActive", true);
			    reqparams.put("comments", "");
			    

			    // ✅ STEP 2: WRAP IN ARRAY
			    JSONArray requestArray = new JSONArray();
			    requestArray.add(reqparams);

			    // ✅ DEBUG (VERY IMPORTANT)
			    System.out.println("REQUEST BODY → " + requestArray.toJSONString());

			    // ✅ STEP 3: SEND REQUEST
			    Response response =
			            httpreq
			                    .body(requestArray.toJSONString())
			                    .post("/UserAndPlant");

			    System.out.println(response.getStatusLine());
			    System.out.println(response.getBody().asString());

			    // ✅ ASSERT (TEST MUST FAIL IF API FAILS)
			    Assert.assertEquals(response.getStatusCode(), 200);

//				httpreq.body(reqparams.toJSONString());
//	//
//				Response response = httpreq.post("/UserAndPlant");
//				ResponseBody body = response.getBody();
//				System.out.println(response.getStatusLine());
//				System.out.println(body.asString());
			}
			@Test
			public void userplantroleapis() {
				

				ExtentTest test = ExtentTestNGListener.getTest();
			    test.info("Starting SMTP Settings Update API");
			    if (test == null) {
			        throw new IllegalStateException(
			            "ExtentTest is null. Check if ExtentTestNGListener is registered.");
			    }
					   RestAssured.baseURI = prop.geturl(); // http://172.16.5.90:7797/api

					    RequestSpecification httpreq =
					            RestAssured.given()
					            .header("Authorization", "Bearer " + TokenManager.getToken())
					                    .header("Content-Type", "application/json")
					                    .header("Accept", "application/json")
					                    .header("userid", "1583")
					                    .header("roleid", "3")
					                    .header("departmentid", "2")
					                    .header("plantid", "1");

					    Response response1 = httpreq.get("/User");
					    Response response2 = httpreq.get("/plant");
					    Response response3 = httpreq.get("/Role");
					    Response response4 = httpreq.get("/loghistory?id=20596");
					    Response response5 = httpreq.get("/UserAndPlant?userId=1848");
					    Response response6 = httpreq.get("/User/GetUserCreationPolicy?plantId=1");
					    Response response7 = httpreq.get("/UserAndPlant?userId=1848");

					    System.out.println(response1.getStatusLine());
					    System.out.println(response2.getStatusLine());
					    System.out.println(response3.getStatusLine());
					    System.out.println(response4.getStatusLine());
					    System.out.println(response5.getStatusLine());
					    System.out.println(response6.getStatusLine());
					    System.out.println(response7.getStatusLine());
		}
	}
