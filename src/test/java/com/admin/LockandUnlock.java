package com.admin;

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
public class LockandUnlock extends propertiesUtils
	{

		propertiesUtils prop = new propertiesUtils();
		
		@Test
		public void lockuser() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			  test.info("Starting Lock the User");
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
				JSONObject reqparams = new JSONObject();

				httpreq.body(reqparams.toJSONString());
	//
				Response response = httpreq.get("/Login/UpdateUserStatus?userId=5&status=4&createdById=2");
				ResponseBody body = response.getBody();
				System.out.println(response.getStatusLine());
				System.out.println(body.asString());
				
				 // ✅ Status validation
			    Assert.assertEquals(response.getStatusCode(), 200);

		}
		@Test
		public void unlockuser() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			  test.info("Starting UnLock the User");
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
				JSONObject reqparams = new JSONObject();

				httpreq.body(reqparams.toJSONString());
	//
				Response response = httpreq.get("/Login/UpdateUserStatus?userId=5&status=6&createdById=2");
				ResponseBody body = response.getBody();
				System.out.println(response.getStatusLine());
				System.out.println(body.asString());
				
				 // ✅ Status validation
			    Assert.assertEquals(response.getStatusCode(), 200);

		}
		
		@Test
		public void lockunlockapis() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			  test.info("Starting Lock & UnLock the User APIS Test");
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

				    Response response1 = httpreq.get("/User/GetByEmployeeId?employeeId=100004");
				    Response response2 = httpreq.get("/loghistory?id=23418");
				    Response response3 = httpreq.get("/UserAndPlant?userId=5");

				    System.out.println(response1.getStatusLine());
				    System.out.println(response2.getStatusLine());
				    System.out.println(response3.getStatusLine());
		}
	}
