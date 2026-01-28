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
public class usercreation extends propertiesUtils
	{
		
		propertiesUtils prop = new propertiesUtils();
		@Test
		public void createuser()
			{
				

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
				reqparams.put("employeeId", "909096");
				reqparams.put("firstName", "Rudra");
				reqparams.put("lastName", "");
				reqparams.put("surName", "R");
				reqparams.put("email", "");
				reqparams.put("mobileNumber", "");
				reqparams.put("salutationId", "1");
				reqparams.put("departmentId", "1");
				reqparams.put("designationId", "1");
				reqparams.put("isActive", "1");
				reqparams.put("educationalQualification", "");
				reqparams.put("address", "");
				reqparams.put("reportingto",0);
				reqparams.put("createdById", "1583");
				reqparams.put("comments", "");
				reqparams.put("plantId", "1");

				httpreq.body(reqparams.toJSONString());
//
				Response response = httpreq.post("/User");
				ResponseBody body = response.getBody();
				System.out.println(response.getStatusLine());
				System.out.println(body.asString());

			}
		
		@Test
		public void edituser() {
			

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

			reqparams.put("id", 1849);
			reqparams.put("employeeId", "909096");
			reqparams.put("firstName", "Dhinesh");
			reqparams.put("lastName", "");
			reqparams.put("surName", "R");
			reqparams.put("email", "");
			reqparams.put("mobileNumber", "");
			reqparams.put("salutationId", 1);
			reqparams.put("departmentId", 5);
			reqparams.put("designationId", 2);
			reqparams.put("isActive", 1);
			reqparams.put("educationalQualification", "");
			reqparams.put("address", "");
			reqparams.put("reportingto", 2);
			reqparams.put("createdById", 1583);
			reqparams.put("comments", "updated");
			reqparams.put("plantId", 1);

			httpreq.body(reqparams.toJSONString());
	//
			Response response = httpreq.put("/User");
			ResponseBody body = response.getBody();
			System.out.println(response.getStatusLine());
			System.out.println(body.asString());
		}
		@Test
		public void disableuser() {
			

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

			reqparams.put("id", 1849);
			reqparams.put("employeeId", "909096");
			reqparams.put("firstName", "Rudra");
			reqparams.put("lastName", "");
			reqparams.put("surName", "S");
			reqparams.put("email", "");
			reqparams.put("mobileNumber", "");
			reqparams.put("salutationId", 1);
			reqparams.put("departmentId", 5);
			reqparams.put("designationId", 2);
			reqparams.put("isActive", 0);
			reqparams.put("educationalQualification", "");
			reqparams.put("address", "");
			reqparams.put("reportingto", 2);
			reqparams.put("createdById", 1583);
			reqparams.put("comments", "disable");
			reqparams.put("plantId", 1);

			httpreq.body(reqparams.toJSONString());
	//
			Response response = httpreq.put("/User");
			ResponseBody body = response.getBody();
			System.out.println(response.getStatusLine());
			System.out.println(body.asString());
		}
		@Test
		public void enableuser() {
			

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

			reqparams.put("id", 1849);
			reqparams.put("employeeId", "909096");
			reqparams.put("firstName", "Rudra");
			reqparams.put("lastName", "");
			reqparams.put("surName", "S");
			reqparams.put("email", "");
			reqparams.put("mobileNumber", "");
			reqparams.put("salutationId", 1);
			reqparams.put("departmentId", 5);
			reqparams.put("designationId", 2);
			reqparams.put("isActive", 1);
			reqparams.put("educationalQualification", "");
			reqparams.put("address", "");
			reqparams.put("reportingto", 2);
			reqparams.put("createdById", 1583);
			reqparams.put("comments", "enabled");
			reqparams.put("plantId", 1);

			httpreq.body(reqparams.toJSONString());
	//
			Response response = httpreq.put("/User");
			ResponseBody body = response.getBody();
			System.out.println(response.getStatusLine());
			System.out.println(body.asString());
		}
		
		@Test
		public void usercreationapis() {
			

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

			    Response response1 = httpreq.get("/plant");
			    Response response2 = httpreq.get("/userformfied");
			    Response response3 = httpreq.get("/User/GetUserCreationPolicy?plantId=1");
			    Response response4 = httpreq.get("/loghistory?id=20532");
			    Response response5 = httpreq.get("/Salutation");
			    Response response6 = httpreq.get("/Department");
			    Response response7 = httpreq.get("/Designation");
			    Response response8 = httpreq.get("/User/GetUsersByLoginUserId?loginUserId=1583");
			    Response response9 = httpreq.get("/User/GetByEmployeeId?employeeId=147963");

			    System.out.println(response1.getStatusLine());
			    System.out.println(response2.getStatusLine());
			    System.out.println(response3.getStatusLine());
			    System.out.println(response4.getStatusLine());
			    System.out.println(response5.getStatusLine());
			    System.out.println(response6.getStatusLine());
			    System.out.println(response7.getStatusLine());
			    System.out.println(response8.getStatusLine());
			    System.out.println(response9.getStatusLine());
		}

	}
