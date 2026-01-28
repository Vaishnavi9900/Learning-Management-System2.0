package com.configurations;

import org.json.simple.JSONObject;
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
public class Venue extends propertiesUtils
	{

		propertiesUtils prop = new propertiesUtils();
		
		@Test
		public void venuealreadyexist() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			
            if(test == null) {
				
				throw new IllegalStateException(
						"ExtentTest is null. Check if ExtentTestNGListener is registered.");
			}
			
			RestAssured.baseURI = "http://172.16.5.90:7798";
			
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
					
					reqparams.put("location","Training Hall-11");

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.post("/api/Venue/alreadyexist");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
			
		}
		@Test
		public void venuecreation() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			
            if(test == null) {
				
				throw new IllegalStateException(
						"ExtentTest is null. Check if ExtentTestNGListener is registered.");
			}
			
			RestAssured.baseURI = "http://172.16.5.90:7798";
			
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
					
					reqparams.put("location","Training Hall-11");
					reqparams.put("enable",true);
					reqparams.put("active",true);
					reqparams.put("plantId",1);
					reqparams.put("createdDate","2026-01-27T06:54:35.198Z");
					reqparams.put("modifiedDate","2026-01-27T06:54:35.198Z");
					reqparams.put("modifiedById",1583);
					reqparams.put("createdById",1583);

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.post("/api/Venue");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
			
		}
		@Test
		public void editvenue() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			
            if(test == null) {
				
				throw new IllegalStateException(
						"ExtentTest is null. Check if ExtentTestNGListener is registered.");
			}
			
			RestAssured.baseURI = "http://172.16.5.90:7798";
			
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
					
					reqparams.put("id",11);
					reqparams.put("location","Training Hall-10");
					reqparams.put("enable",true);
					reqparams.put("active",true);
					reqparams.put("plantId",1);
					reqparams.put("createdDate","2026-01-27T06:54:35.198Z");
					reqparams.put("modifiedDate","2026-01-27T06:54:35.198Z");
					reqparams.put("modifiedById",1583);
					reqparams.put("createdById",1583);
					reqparams.put("comments","update venue record");

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.put("/api/Venue");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
			
		}
		
		@Test
		public void disablevenue() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			
            if(test == null) {
				
				throw new IllegalStateException(
						"ExtentTest is null. Check if ExtentTestNGListener is registered.");
			}
			
			RestAssured.baseURI = "http://172.16.5.90:7798";
			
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
					
					reqparams.put("id",11);
					reqparams.put("location","Training Hall-10");
					reqparams.put("enable",false);
					reqparams.put("active",true);
					reqparams.put("plantId",1);
					reqparams.put("createdDate","2026-01-27T06:54:35.198Z");
					reqparams.put("modifiedDate","2026-01-27T06:54:35.198Z");
					reqparams.put("modifiedById",1583);
					reqparams.put("createdById",1583);
					reqparams.put("comments","disable this venue record");

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.put("/api/Venue");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
			
		}
		
		@Test
		public void enablevenue() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			
            if(test == null) {
				
				throw new IllegalStateException(
						"ExtentTest is null. Check if ExtentTestNGListener is registered.");
			}
			
			RestAssured.baseURI = "http://172.16.5.90:7798";
			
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
					
					reqparams.put("id",11);
					reqparams.put("location","Training Hall-10");
					reqparams.put("enable",true);
					reqparams.put("active",true);
					reqparams.put("plantId",1);
					reqparams.put("createdDate","2026-01-27T06:54:35.198Z");
					reqparams.put("modifiedDate","2026-01-27T06:54:35.198Z");
					reqparams.put("modifiedById",1583);
					reqparams.put("createdById",1583);
					reqparams.put("comments","enable this venue record");

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.put("/api/Venue");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
			
		}
		
		@Test
		public void venueapis() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			
            if(test == null) {
				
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
			
			    Response response1 = httpreq.get("http://172.16.5.90:7798/api/Venue");
			    Response response2 = httpreq.get("/loghistory?id=23834");
			   // Response response3 = httpreq.get("/loghistory?id=23834");

			    System.out.println(response1.getStatusLine());
			    System.out.println(response2.getStatusLine());
			  //  System.out.println(response3.getStatusLine());
			
		}
	}
