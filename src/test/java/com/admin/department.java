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
public class department extends propertiesUtils
	{

		propertiesUtils prop = new propertiesUtils();

		@Test
		public void createdepartment() {
			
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
			reqparams.put("name", "Dept191");
			reqparams.put("departmentCode", "2828");
			reqparams.put("isActive", true);
			reqparams.put("createdById", "1583");
			reqparams.put("comments", "");
			reqparams.put("plantId", "1");

			httpreq.body(reqparams.toJSONString());
//
			Response response = httpreq.post("/department");
			ResponseBody body = response.getBody();
			System.out.println(response.getStatusLine());
			System.out.println(body.asString());
		}
		
		@Test
		public void editdepartment() {
			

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
			
			reqparams.put("id", "1065");
			reqparams.put("name", "Dept001");
			reqparams.put("departmentCode", "28001");
			reqparams.put("isActive", true);
			reqparams.put("createdById", "1583");
			reqparams.put("comments", "update");
			reqparams.put("plantId", "1");

			httpreq.body(reqparams.toJSONString());
//
			Response response = httpreq.put("/department");
			ResponseBody body = response.getBody();
			System.out.println(response.getStatusLine());
			System.out.println(body.asString());
		}
		
		@Test
		public void disabledepartment() {
			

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
			
			reqparams.put("id", "1065");
			reqparams.put("name", "Dept001");
			reqparams.put("departmentCode", "28001");
			reqparams.put("isActive", false);
			reqparams.put("createdById", "1583");
			reqparams.put("comments", "disable the record");
			reqparams.put("plantId", "1");

			httpreq.body(reqparams.toJSONString());
//
			Response response = httpreq.put("/department");
			ResponseBody body = response.getBody();
			System.out.println(response.getStatusLine());
			System.out.println(body.asString());
		}
		
		@Test
		public void enabledepartment() {
			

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
			
			reqparams.put("id", "1065");
			reqparams.put("name", "Dept001");
			reqparams.put("departmentCode", "28001");
			reqparams.put("isActive", true);
			reqparams.put("createdById", "1583");
			reqparams.put("comments", "enable the record");
			reqparams.put("plantId", "1");

			httpreq.body(reqparams.toJSONString());
//
			Response response = httpreq.put("/department");
			ResponseBody body = response.getBody();
			System.out.println(response.getStatusLine());
			System.out.println(body.asString());
		}
		
		@Test
		public void departmentapis() {
			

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

				    Response response1 = httpreq.get("/department");
				    Response response2 = httpreq.get("/loghistory?id=20596");
				    Response response3 = httpreq.get("/department/getbyid?id=1065");

				    System.out.println(response1.getStatusLine());
				    System.out.println(response2.getStatusLine());
				    System.out.println(response3.getStatusLine());
		}
	}
