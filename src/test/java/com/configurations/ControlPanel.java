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
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;


@Listeners(ExtentTestNGListener.class)
public class ControlPanel extends propertiesUtils
	{

		propertiesUtils prop = new propertiesUtils();
		
		@Test
		public void controlpanelsettings() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			test.info("Start control panel settings");
			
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
			 // 🔹 Build role access object
		    JSONObject roleObj = new JSONObject();
		    roleObj.put("id", 0);
		    roleObj.put("featureId", 0);
		    roleObj.put("roleId", 3);
		    roleObj.put("plantId", 0);
		    roleObj.put("active", true);
		    roleObj.put("createdById", 1583);
		    roleObj.put("modifiedById", 1583);
		    roleObj.put("isSelect", true);
		    roleObj.put("roleName", "STC");
		    roleObj.put("levelId", 4);

		    roleObj.put("trainingAccessLevelId", 1);
		    roleObj.put("adminAccessLevelId", 1);
		    roleObj.put("configurationAccessLevelId", 1);
		    roleObj.put("reportsAccessLevelId", 1);
		    roleObj.put("courseAccessLevelId", 1);
		    roleObj.put("assignedTrainingsAccessLevelId", 1);
		    roleObj.put("annualTrainingCalenderAccessLevelId", 1);
		    roleObj.put("classRoomTrainingCalenderAccessLevelId", 1);
		    roleObj.put("jobDescriptionAccessLevelId",1);
		    roleObj.put("dashboardAccessLevelId", 1);
		    roleObj.put("jobDescriptionId", 2);

		    // 🔹 Wrap object in ARRAY (IMPORTANT)
		    JSONArray payloadArray = new JSONArray();
		    payloadArray.add(roleObj);

		    httpreq.body(payloadArray.toJSONString());

		    Response response =
		            httpreq.post("/api/FeaturePermission/updateroleaccess");

		    System.out.println(response.getStatusLine());
		    System.out.println(response.getBody().asString());

		    // ✅ Assertions
		    Assert.assertEquals(response.getStatusCode(), 200);
		    test.pass("Control panel settings updated successfully");
		}
		
		@Test
		public void controlpanelapis() {
			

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
				    
				    Response response1 = httpreq.get("/api/Feature");
				    Response response2 = httpreq.get("http://172.16.5.90:7797/api/loghistory?id=23591");
				    Response response3 = httpreq.get("/api/FeaturePermission/getRolesWithLevels?levelId=4");
				    Response response4 = httpreq.get("/api/ViewAccess?featureId=20&roleId=3");

				    System.out.println(response1.getStatusLine());
				    System.out.println(response2.getStatusLine());
				    System.out.println(response3.getStatusLine());
				    System.out.println(response4.getStatusLine());
		}
	}
