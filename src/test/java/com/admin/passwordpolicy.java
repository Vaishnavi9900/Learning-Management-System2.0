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
public class passwordpolicy extends propertiesUtils
	{
		
		propertiesUtils prop = new propertiesUtils();
		
		
		@Test
		public void passwordpolicysetup() {
			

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
			
			reqparams.put("id",44);
			reqparams.put("plantId",1);
			reqparams.put("expiryDays",100);
			reqparams.put("maxInvalidCount",2);
			reqparams.put("uppercaseCount",1);
			reqparams.put("lowerCaseCount",1);
			reqparams.put("numericCount",1);
			reqparams.put("specialCharactersCount",1);
			reqparams.put("length",7);
			reqparams.put("expiryAlertDays",5);
			reqparams.put("historyCount",0);
			reqparams.put("createdOn", "2026-01-09T11:31:01.771Z");
			reqparams.put("modifiedOn", "2026-01-09T11:31:01.771Z");
			reqparams.put("modifiedById",1583);
			reqparams.put("isActive", true);
			reqparams.put("plantId",1);

			httpreq.body(reqparams.toJSONString());
//
			Response response = httpreq.put("/PasswordPolicy");
			ResponseBody body = response.getBody();
			System.out.println(response.getStatusLine());
			System.out.println(body.asString());
			
			Assert.assertEquals(response.getStatusCode(), 200,
				    "Password policy update failed");

				int responseId = response.jsonPath().getInt("id");
				Assert.assertEquals(responseId, 44,
				    "Password policy ID should not change on update");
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

				    Response response1 = httpreq.get("/PasswordPolicy?plantId=1");
				    Response response2 = httpreq.get("/loghistory?id=20688");
				    Response response3 = httpreq.get("/loghistory?id=20682");

				    System.out.println(response1.getStatusLine());
				    System.out.println(response2.getStatusLine());
				    System.out.println(response3.getStatusLine());
	}
	}
