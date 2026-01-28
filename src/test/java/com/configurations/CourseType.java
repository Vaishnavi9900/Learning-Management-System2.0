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
public class CourseType extends propertiesUtils
	{

		propertiesUtils prop = new propertiesUtils();
		
		@Test
		public void coursetypecreationAlreadyExist() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			test.info("Start Course type creation with already existed data");
			
			if(test==null) {
				throw new IllegalStateException(
						"ExtentTest is null. Check if ExtentTestNGListener is registered.");
			}
			
			RestAssured.baseURI="http://172.16.5.90:7798";
			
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
					
					reqparams.put("id",0);
					reqparams.put("name", "Testing1");
					reqparams.put("subType", "Test1");
					reqparams.put("plantId",1);
					reqparams.put("enable",true);
					reqparams.put("active",true);
					reqparams.put("comments", "");
					reqparams.put("createdById",1583);
					reqparams.put("createdDate", "2026-01-23T08:45:18.645Z");
					reqparams.put("modifiedById",1583);
					reqparams.put("modifiedDate", "2026-01-23T08:45:18.645Z");

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.post("/api/trainingtype/alreadyexist");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
				}
		
		@Test
		public void coursetypecreation() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			test.info("Start Course type creation");
			
			if(test==null) {
				throw new IllegalStateException(
						"ExtentTest is null. Check if ExtentTestNGListener is registered.");
			}
			
			RestAssured.baseURI="http://172.16.5.90:7798";
			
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
					
					reqparams.put("id",0);
					reqparams.put("name", "Testing1");
					reqparams.put("subType", "Test1");
					reqparams.put("plantId",1);
					reqparams.put("enable",true);
					reqparams.put("active",true);
					reqparams.put("comments", "");
					reqparams.put("createdById",1583);
					reqparams.put("createdDate", "2026-01-23T08:45:18.645Z");
					reqparams.put("modifiedById",1583);
					reqparams.put("modifiedDate", "2026-01-23T08:45:18.645Z");

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.post("/api/trainingtype");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
				}
		
		@Test
		public void editcoursetype() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			test.info("Start Edit Course type");
			
			if(test==null) {
				throw new IllegalStateException(
						"ExtentTest is null. Check if ExtentTestNGListener is registered.");
			}
			
			RestAssured.baseURI="http://172.16.5.90:7798";
			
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
					
					reqparams.put("id",35);
					reqparams.put("name", "Testing2");
					reqparams.put("subType", "Test2");
					reqparams.put("plantId",1);
					reqparams.put("enable",true);
					reqparams.put("active",true);
					reqparams.put("comments", "update");
					reqparams.put("createdById",1583);
					reqparams.put("createdDate", "2026-01-23T08:45:18.645Z");
					reqparams.put("modifiedById",1583);
					reqparams.put("modifiedDate", "2026-01-23T08:45:18.645Z");

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.put("/api/trainingtype");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
				}
		
		@Test
		public void disablecoursetype() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			test.info("Start Disable Course type");
			
			if(test==null) {
				throw new IllegalStateException(
						"ExtentTest is null. Check if ExtentTestNGListener is registered.");
			}
			
			RestAssured.baseURI="http://172.16.5.90:7798";
			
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
					
					reqparams.put("id",35);
					reqparams.put("name", "Testing2");
					reqparams.put("subType", "Test2");
					reqparams.put("plantId",1);
					reqparams.put("enable",false);
					reqparams.put("active",true);
					reqparams.put("comments", "disable");
					reqparams.put("createdById",1583);
					reqparams.put("createdDate", "2026-01-23T08:45:18.645Z");
					reqparams.put("modifiedById",1583);
					reqparams.put("modifiedDate", "2026-01-23T08:45:18.645Z");

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.put("/api/trainingtype");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
				}
		
		@Test
		public void enablecoursetype() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			test.info("Start Enable Course type");
			
			if(test==null) {
				throw new IllegalStateException(
						"ExtentTest is null. Check if ExtentTestNGListener is registered.");
			}
			
			RestAssured.baseURI="http://172.16.5.90:7798";
			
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
					
					reqparams.put("id",35);
					reqparams.put("name", "Testing2");
					reqparams.put("subType", "Test2");
					reqparams.put("plantId",1);
					reqparams.put("enable",true);
					reqparams.put("active",true);
					reqparams.put("comments", "enable");
					reqparams.put("createdById",1583);
					reqparams.put("createdDate", "2026-01-23T08:45:18.645Z");
					reqparams.put("modifiedById",1583);
					reqparams.put("modifiedDate", "2026-01-23T08:45:18.645Z");

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.put("/api/trainingtype");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
				}
		
		@Test
		public void coursetypeapis() {
			

			ExtentTest test = ExtentTestNGListener.getTest();
		    test.info("Starting SMTP Settings Update API");
		    if (test == null) {
		        throw new IllegalStateException(
		            "ExtentTest is null. Check if ExtentTestNGListener is registered.");
		    }
				   RestAssured.baseURI = "http://172.16.5.90:7798"; // http://172.16.5.90:7797/api

				    RequestSpecification httpreq =
				            RestAssured.given()
				            .header("Authorization", "Bearer " + TokenManager.getToken())
				                    .header("Content-Type", "application/json")
				                    .header("Accept", "application/json")
				                    .header("userid", "1583")
				                    .header("roleid", "3")
				                    .header("departmentid", "2")
				                    .header("plantid", "1");
				    
				    Response response1 = httpreq.get("api//trainingtype");
				    Response response2 = httpreq.get("api/loghistory?id=23591");
				    Response response3 = httpreq.get("api/ViewAccess?featureId=9&roleId=3");
				    Response response4 = httpreq.get("/api/trainingtype/GetById?id=35");

				    System.out.println(response1.getStatusLine());
				    System.out.println(response2.getStatusLine());
				    System.out.println(response3.getStatusLine());
		}
	}
