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
public class SMTP extends propertiesUtils
	{
		propertiesUtils prop = new propertiesUtils();
		
		@Test
		public void smtpdefaultsettings() {
			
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
			
			 String requestPassword = "123";
			reqparams.put("id",39);
			reqparams.put("plantId",1);
			reqparams.put("useRandomPassword",false);
			reqparams.put("smtpServer","172.16.5.167");
			reqparams.put("smtpPort",587);
			reqparams.put("fromMailId","Apptesting@audreeinfotech.com");
			reqparams.put("smtpUserName","Apptesting@audreeinfotech.com");
			reqparams.put("smtpUserPassword","App$@1234");
			reqparams.put("sslEnable",false);
			reqparams.put("defaultPassword",requestPassword);
			reqparams.put("createdOn","2026-01-20T05:35:23.186Z");
			reqparams.put("modifiedOn", "2026-01-20T05:35:23.186Z");
			reqparams.put("modifiedById",1583);
			reqparams.put("createdById", 1583);
			reqparams.put("isActive",true);

			httpreq.body(reqparams.toJSONString());
//
			Response response = httpreq.put("/SmtpSetting");
			ResponseBody body = response.getBody();
			System.out.println(response.getStatusLine());
			System.out.println(body.asString());
			
			 // ✅ Status validation
		    Assert.assertEquals(response.getStatusCode(), 200);

		    // 🔍 Extract defaultPassword from response
		    String responseDefaultPassword =
		        response.jsonPath().getString("defaultPassword");

		    // 🔐 ASSERTION: password should NOT be same as request
		    Assert.assertNotEquals(
		        responseDefaultPassword,
		        requestPassword,
		        "Default password should be encrypted or overridden by backend"
		    );
			
		}
		
		@Test
		public void smtprandomsettings() {
			
			 ExtentTest test = ExtentTestNGListener.getTest();
			    test.info("Starting SMTP Settings Update API");

			    RestAssured.baseURI = prop.geturl();

			    RequestSpecification httpreq = RestAssured.given()
			    		.header("Authorization", "Bearer " + TokenManager.getToken())
			        .header("Content-Type", "application/json")
			        .header("Accept", "application/json")
			        .header("userid", "1583")
			        .header("roleid", "3")
			        .header("departmentid", "2")
			        .header("plantid", "1")
			        .header("origin", "http://172.16.5.90:7799")
			        .header("referer", "http://172.16.5.90:7799/");

			
			// 🔹 GET existing SMTP config
			Response getResponse = httpreq.get("/SmtpSetting?plantId=1");
			Assert.assertEquals(getResponse.getStatusCode(), 200);

			System.out.println(getResponse.asPrettyString());

			// 🔹 Extract ID correctly
			Integer smtpId = getResponse.jsonPath().getInt("data.id");
			Assert.assertNotNull(smtpId);

			// 🔹 Build PUT payload
			JSONObject reqparams = new JSONObject();
			reqparams.put("id", smtpId);
			reqparams.put("plantId", 1);
			reqparams.put("useRandomPassword", true);
			reqparams.put("smtpServer", "172.16.5.167");
			reqparams.put("smtpPort", 587);
			reqparams.put("fromMailId", "Apptesting@audreeinfotech.com");
			reqparams.put("smtpUserName", "Apptesting@audreeinfotech.com");
			reqparams.put("smtpUserPassword", "App$@1234");
			reqparams.put("sslEnable", false);
			reqparams.put("defaultPassword", "");
			reqparams.put("modifiedById", 1583);
			reqparams.put("createdById", 1583);
			reqparams.put("isActive", true);

			httpreq.body(reqparams.toJSONString());

			// 🔹 PUT update
			Response putResponse = httpreq.put("/SmtpSetting");
			System.out.println(putResponse.asPrettyString());

			Assert.assertEquals(putResponse.getStatusCode(), 200);
		}
		
		@Test
		public void smtpapis() {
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

				    Response response1 = httpreq.get("/SmtpSetting?plantId=1");
				    Response response2 = httpreq.get("/loghistory?id=21614");

				    System.out.println(response1.getStatusLine());
				    System.out.println(response2.getStatusLine());
				  //  System.out.println(response3.getStatusLine());
	}
	}
