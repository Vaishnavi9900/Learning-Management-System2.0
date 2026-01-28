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
public class plantCreation extends propertiesUtils
	{

		propertiesUtils prop = new propertiesUtils();
		
		@Test
		public void plantcreation() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			 test.info("CReating the plant");
			
			 if (test == null) {
			        throw new IllegalStateException(
			            "ExtentTest is null. Check if ExtentTestNGListener is registered.");
			    }
			 
			
			 
			 RestAssured.baseURI= prop.geturl();
			 RequestSpecification httpreq = RestAssured.given()
					 .header("Authorization", "Bearer " + TokenManager.getToken())
				        .header("Content-Type", "application/json")
				        .header("Accept", "application/json")

				        // 🔑 REQUIRED BUSINESS HEADERS
				        .header("userid", "2")
				        .header("roleid", "11")
				        .header("departmentid", "1")
				        .header("plantid", "1")
				        .header("origin", "http://172.16.5.90:7799")
				        .header("referer", "http://172.16.5.90:7799/");
					JSONObject reqparams = new JSONObject();

					reqparams.put("id",0);
					reqparams.put("name", "Audree-II");
					reqparams.put("code", "AUDI");
					reqparams.put("isActive",true);
					reqparams.put("createdById",2);
					reqparams.put("comments", "");
					
					httpreq.body(reqparams.toJSONString());
			        Response response = httpreq.post("/plant");
			        ResponseBody body = response.getBody();
			        
			        System.out.println(response.getStatusLine());
					System.out.println(body.asString());
					
					 // ✅ Status validation
				    Assert.assertEquals(response.getStatusCode(), 200);
		}
		
		@Test
		public void editplantcretion() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			 test.info("CReating the plant");
			
			 if (test == null) {
			        throw new IllegalStateException(
			            "ExtentTest is null. Check if ExtentTestNGListener is registered.");
			    }
			 
			
			 
			 RestAssured.baseURI= prop.geturl();
			 RequestSpecification httpreq = RestAssured.given()
					 .header("Authorization", "Bearer " + TokenManager.getToken())
				        .header("Content-Type", "application/json")
				        .header("Accept", "application/json")

				        // 🔑 REQUIRED BUSINESS HEADERS
				        .header("userid", "2")
				        .header("roleid", "11")
				        .header("departmentid", "1")
				        .header("plantid", "1")
				        .header("origin", "http://172.16.5.90:7799")
				        .header("referer", "http://172.16.5.90:7799/");
					JSONObject reqparams = new JSONObject();

					reqparams.put("id",13);
					reqparams.put("name", "Audree-III");
					reqparams.put("code", "AUDIII");
					reqparams.put("isActive",true);
					reqparams.put("createdById",2);
					reqparams.put("comments", "update code");
					
					httpreq.body(reqparams.toJSONString());
			        Response response = httpreq.put("/plant");
			        ResponseBody body = response.getBody();
			        
			        System.out.println(response.getStatusLine());
					System.out.println(body.asString());
					
					 // ✅ Status validation
				    Assert.assertEquals(response.getStatusCode(), 200);
		}
		
		@Test
		public void disableplantcretion() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			 test.info("CReating the plant");
			
			 if (test == null) {
			        throw new IllegalStateException(
			            "ExtentTest is null. Check if ExtentTestNGListener is registered.");
			    }
			 
			
			 
			 RestAssured.baseURI= prop.geturl();
			 RequestSpecification httpreq = RestAssured.given()
					 .header("Authorization", "Bearer " + TokenManager.getToken())
				        .header("Content-Type", "application/json")
				        .header("Accept", "application/json")

				        // 🔑 REQUIRED BUSINESS HEADERS
				        .header("userid", "2")
				        .header("roleid", "11")
				        .header("departmentid", "1")
				        .header("plantid", "1")
				        .header("origin", "http://172.16.5.90:7799")
				        .header("referer", "http://172.16.5.90:7799/");
					JSONObject reqparams = new JSONObject();

					reqparams.put("id",13);
					reqparams.put("name", "Audree-III");
					reqparams.put("code", "AUDIII");
					reqparams.put("isActive",false);
					reqparams.put("createdById",2);
					reqparams.put("comments", "disable the record");
					
					httpreq.body(reqparams.toJSONString());
			        Response response = httpreq.put("/plant");
			        ResponseBody body = response.getBody();
			        
			        System.out.println(response.getStatusLine());
					System.out.println(body.asString());
					
					 // ✅ Status validation
				    Assert.assertEquals(response.getStatusCode(), 200);
		}
		
		@Test
		public void enableplantcretion() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			 test.info("CReating the plant");
			
			 if (test == null) {
			        throw new IllegalStateException(
			            "ExtentTest is null. Check if ExtentTestNGListener is registered.");
			    }
			 
			
			 
			 RestAssured.baseURI= prop.geturl();
			 RequestSpecification httpreq = RestAssured.given()
					 .header("Authorization", "Bearer " + TokenManager.getToken())
				        .header("Content-Type", "application/json")
				        .header("Accept", "application/json")

				        // 🔑 REQUIRED BUSINESS HEADERS
				        .header("userid", "2")
				        .header("roleid", "11")
				        .header("departmentid", "1")
				        .header("plantid", "1")
				        .header("origin", "http://172.16.5.90:7799")
				        .header("referer", "http://172.16.5.90:7799/");
					JSONObject reqparams = new JSONObject();

					reqparams.put("id",13);
					reqparams.put("name", "Audree-III");
					reqparams.put("code", "AUDIII");
					reqparams.put("isActive",true);
					reqparams.put("createdById",2);
					reqparams.put("comments", "enable the record");
					
					httpreq.body(reqparams.toJSONString());
			        Response response = httpreq.put("/plant");
			        ResponseBody body = response.getBody();
			        
			        System.out.println(response.getStatusLine());
					System.out.println(body.asString());
					
					 // ✅ Status validation
				    Assert.assertEquals(response.getStatusCode(), 200);
		}
		@Test
		public void plantcreationapis() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			  test.info("Starting Lock & UnLock the User APIS Test");
			    if (test == null) {
			        throw new IllegalStateException(
			            "ExtentTest is null. Check if ExtentTestNGListener is registered.");
			    }
				   RestAssured.baseURI = prop.geturl(); // http://172.16.5.90:7797/api

				    RequestSpecification httpreq =
				            RestAssured.given().header("Authorization", "Bearer " + TokenManager.getToken()).header("Authorization", prop.getbearertoken())
				                    .header("Content-Type", "application/json")
				                    .header("Accept", "application/json")
				                    .header("userid", "1583")
				                    .header("roleid", "3")
				                    .header("departmentid", "2")
				                    .header("plantid", "1");

				    Response response1 = httpreq.get("/plant");
				    Response response2 = httpreq.get("/loghistory?id=23531");

				    System.out.println(response1.getStatusLine());
				    System.out.println(response2.getStatusLine());
				
		}
	}
