package com.admin;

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
public class salutation extends propertiesUtils
	{
		
		propertiesUtils prop = new propertiesUtils();

		@Test
		public void createsalutation() {
			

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
			JSONObject reqparams = new JSONObject();
			
			reqparams.put("id", "0");
			reqparams.put("name", "mssssss");
			reqparams.put("isActive", true);
			reqparams.put("createdById", "1583");
			reqparams.put("comments", "");
			reqparams.put("plantId", "1");

			httpreq.body(reqparams.toJSONString());
//
			Response response = httpreq.post("/salutation");
			ResponseBody body = response.getBody();
			System.out.println(response.getStatusLine());
			System.out.println(body.asString());
		}
		
		@Test
		public void editsalutation() {
			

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
			JSONObject reqparams = new JSONObject();
			
			reqparams.put("id", "1125");
			reqparams.put("name", "ms1221");
			reqparams.put("isActive", true);
			reqparams.put("createdById", "1583");
			reqparams.put("comments", "update");
			reqparams.put("plantId", "1");

			httpreq.body(reqparams.toJSONString());
//
			Response response = httpreq.put("/salutation");
			ResponseBody body = response.getBody();
			System.out.println(response.getStatusLine());
			System.out.println(body.asString());
		}
		
		@Test
		public void disablesalutation() {
			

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
			JSONObject reqparams = new JSONObject();
			
			reqparams.put("id", "1125");
			reqparams.put("name", "ms1221");
			reqparams.put("isActive", false);
			reqparams.put("createdById", "1583");
			reqparams.put("comments", "disable the record");
			reqparams.put("plantId", "1");

			httpreq.body(reqparams.toJSONString());
//
			Response response = httpreq.put("/salutation");
			ResponseBody body = response.getBody();
			System.out.println(response.getStatusLine());
			System.out.println(body.asString());
		}
		
		@Test
		public void enablesalutation() {
			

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
			JSONObject reqparams = new JSONObject();
			
			reqparams.put("id", "1125");
			reqparams.put("name", "ms1221");
			reqparams.put("isActive", true);
			reqparams.put("createdById", "1583");
			reqparams.put("comments", "enable the record");
			reqparams.put("plantId", "1");

			httpreq.body(reqparams.toJSONString());
//
			Response response = httpreq.put("/salutation");
			ResponseBody body = response.getBody();
			System.out.println(response.getStatusLine());
			System.out.println(body.asString());
		}
		
		@Test
		public void salutationapis() {
			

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

				    Response response1 = httpreq.get("/salutation");
				    Response response2 = httpreq.get("/loghistory?id=20596");
				    Response response3 = httpreq.get("/salutation/getbyid?id=1124");

				    System.out.println(response1.getStatusLine());
				    System.out.println(response2.getStatusLine());
				    System.out.println(response3.getStatusLine());
		}
	}
