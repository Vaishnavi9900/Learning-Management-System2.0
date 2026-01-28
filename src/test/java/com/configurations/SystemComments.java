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
public class SystemComments extends propertiesUtils
	{

		propertiesUtils prop = new propertiesUtils();
		
		@Test
		public void systemcommentscreation() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			
            if(test == null) {
				
				throw new IllegalStateException(
						"ExtentTest is null. Check if ExtentTestNGListener is registered.");
			}
			
            RestAssured.baseURI = "http://172.16.5.90:7798";

            JSONObject reqparams = new JSONObject();
            reqparams.put("roleId", 4);
            reqparams.put("roleName", "Trainee");
            reqparams.put("comment", "Attended");
            reqparams.put("plantId", 1);
            reqparams.put("createdById", 1583);
            reqparams.put("active", true);
            reqparams.put("enable", true);
//            reqparams.put("roleId", 4);
//            reqparams.put("roleName", "Trainee");
//            reqparams.put("comment", "Training Completed");
//            reqparams.put("plantId", 1);
//            reqparams.put("createdById", 1583);
//            reqparams.put("active", true);
//            reqparams.put("enable", true);

            JSONArray requestArray = new JSONArray();
            requestArray.add(reqparams);

            System.out.println("REQUEST BODY → " + requestArray.toJSONString());

            Response response = RestAssured.given()
                    .header("Authorization", "Bearer " + TokenManager.getToken())
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)

                    // 🔑 REQUIRED BUSINESS HEADERS
                    .header("userid", "1583")
                    .header("roleid", "3")
                    .header("departmentid", "2")
                    .header("plantid", "1")
                    .header("origin", "http://172.16.5.90:7799")
                    .header("referer", "http://172.16.5.90:7799/")

                    .body(requestArray.toJSONString())
                    .when()
                    .post("/api/comments")
                    .then()
                    .log().all()
                    .extract().response();

            Assert.assertEquals(response.getStatusCode(), 200, "System comment creation failed!");
        }
		
		@Test
		public void systemcommentsalreadyexist() {
			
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
					
					reqparams.put("Id",29);
					reqparams.put("roleId",4);
					reqparams.put("comment","tRAINING cOMPLETED");
					reqparams.put("enable",true);
					reqparams.put("createdById",1583);
					reqparams.put("plantId",1);
					reqparams.put("active",true);

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.post("/api/trainingtype/alreadyexist");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
			
		}
		
		@Test
		public void editsystemcomments() {
			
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
					
					reqparams.put("Id",29);
					reqparams.put("roleId",4);
					reqparams.put("comment","Training Completed");
					reqparams.put("enable",true);
					reqparams.put("createdById",1583);
					reqparams.put("plantId",1);
					reqparams.put("active",true);

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.put("/api/Comments");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
			
		}
		
		@Test
		public void disablesystemcomments() {
			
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
					
					reqparams.put("Id",29);
					reqparams.put("roleId",4);
					reqparams.put("comment","Training Completed");
					reqparams.put("enable",false);
					reqparams.put("createdById",1583);
					reqparams.put("plantId",1);
					reqparams.put("active",true);

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.put("/api/Comments");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
			
		}
		
		
		@Test
		public void enablesystemcomments() {
			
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
					
					reqparams.put("Id",29);
					reqparams.put("roleId",4);
					reqparams.put("comment","Training Completed");
					reqparams.put("enable",true);
					reqparams.put("createdById",1583);
					reqparams.put("plantId",1);
					reqparams.put("active",true);

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.put("/api/Comments");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
			
		}
		@Test
		public void systemcommentsapis() {
			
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
			
			    Response response1 = httpreq.get("/role");
			    Response response2 = httpreq.get("http://172.16.5.90:7798/api/Comments");
			    Response response3 = httpreq.get("/loghistory?id=23870");
			    Response response4 = httpreq.get("http://172.16.5.90:7798/api/ViewAccess?featureId=9&roleId=3");
			    Response response5 = httpreq.get("http://172.16.5.90:7798/api/Comments/GetById?id=29");
			    
			    System.out.println(response1.getStatusLine());
			    System.out.println(response2.getStatusLine());
			    System.out.println(response3.getStatusLine());
			    System.out.println(response4.getStatusLine());
			    System.out.println(response5.getStatusLine());
			
		}
	}
