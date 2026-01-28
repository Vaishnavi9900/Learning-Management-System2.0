package com.configurations;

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
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;


@Listeners(ExtentTestNGListener.class)
public class FlowConfiguration extends propertiesUtils
	{

		propertiesUtils prop = new propertiesUtils();
		
		@Test
		public void flowconfiguration() {
			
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
			JSONObject flowConfig = new JSONObject();
			flowConfig.put("isInduction", true);
			flowConfig.put("isFst", false);
			flowConfig.put("workflowOrder", "IN_OJT_JD");
			flowConfig.put("comments", null);
			flowConfig.put("departmentId", 0);
			flowConfig.put("enable", true);
			flowConfig.put("active", true);
			flowConfig.put("plantId", 1);
			flowConfig.put("createdById", 1583);

			JSONObject requestBody = new JSONObject();
		    requestBody.put("flowConfiguration", flowConfig);

		    System.out.println("REQUEST BODY → " + requestBody.toJSONString());

		    Response response = httpreq
		        .body(requestBody.toJSONString())
		        .post("/api/FlowConfiguration/alreadyexist"); // ✅ real endpoint here

		    System.out.println("STATUS → " + response.getStatusCode());
		    System.out.println("RESPONSE → " + response.getBody().asString());

		    Assert.assertEquals(response.getStatusCode(), 200);
        }
		
		@Test
		public void flowconfigurationsettings() {
			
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
			JSONObject flowConfig = new JSONObject();
			flowConfig.put("id", 0);
			flowConfig.put("name", "AI ML");
			flowConfig.put("departmentId", 4); // ❗ real department id
			flowConfig.put("isInduction", true);
			flowConfig.put("isFST", false);     // ❗ correct key
			flowConfig.put("workflowOrder", "IN_OJT_JD");
			flowConfig.put("comments", null);
			flowConfig.put("enable", true);
			flowConfig.put("active", true);
			flowConfig.put("plantId", 1);
			flowConfig.put("createdById", 1583);

			JSONArray requestBody = new JSONArray();
			requestBody.add(flowConfig);

			System.out.println("REQUEST BODY → " + requestBody.toJSONString());

			Response response = httpreq
			        .body(requestBody.toJSONString())
			        .post("/api/FlowConfiguration/multipleDepartments");

			System.out.println("STATUS → " + response.getStatusCode());
			System.out.println("RESPONSE → " + response.getBody().asString());

			Assert.assertEquals(response.getStatusCode(), 200);

        }
		
		@Test
		public void flowconfigurationapis() {
			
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
			
			    Response response1 = httpreq.get("/department");
			    Response response2 = httpreq.get("http://172.16.5.90:7798/api/FlowConfiguration?plantId=1");
			    Response response3 = httpreq.get("/loghistory?id=23870");
			    Response response4 = httpreq.get("http://172.16.5.90:7798/api/FlowConfiguration/getFlowConfigurationById?departmentId=4&plantId=1");
			    Response response5 = httpreq.get("http://172.16.5.90:7798/api/Comments/GetById?id=29");
			    
			    System.out.println(response1.getStatusLine());
			    System.out.println(response2.getStatusLine());
			    System.out.println(response3.getStatusLine());
			    System.out.println(response4.getStatusLine());
			    System.out.println(response5.getStatusLine());
			
		}
	}
