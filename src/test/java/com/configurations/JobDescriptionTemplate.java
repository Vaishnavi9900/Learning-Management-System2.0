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
public class JobDescriptionTemplate extends propertiesUtils
	{

		propertiesUtils prop = new propertiesUtils();
		
		@Test
		public void jobdescriptiontemplatealreadyexist() {
			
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
					
					reqparams.put("Id",0);
					reqparams.put("ModifiedById",1583);
					reqparams.put("DepartmentId",5);
					reqparams.put("DesignationId","1016");
					reqparams.put("Description","1. Develop the code");
					reqparams.put("plantId",1);

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.post("/api/JobDescriptionTemplate/AlreadyExist");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
			
		}
		
		@Test
		public void jobdescriptiontemplatecreation() {
			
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
					
					reqparams.put("Id",0);
					reqparams.put("ModifiedById",1583);
					reqparams.put("DepartmentId",5);
					reqparams.put("DesignationId","1016");
					reqparams.put("Description","1. Develop the code");
					reqparams.put("plantId",1);

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.post("/api/JobDescriptionTemplate");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
			
		}
		
		@Test
		public void editjobdescriptiontemplate() {
			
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
					
					reqparams.put("Id",11);
					reqparams.put("ModifiedById",1583);
					reqparams.put("DepartmentId",5);
					reqparams.put("DesignationId","1016");
					reqparams.put("Description","1. Develop the code\\n2. Push the code to GIT");
					reqparams.put("plantId",1);

					httpreq.body(reqparams.toJSONString());
		//
					Response response = httpreq.put("/api/JobDescriptionTemplate");
					ResponseBody body = response.getBody();
					System.out.println(response.getStatusLine());
					System.out.println(body.asString());
			
		}
		
		@Test
		public void jobdescriptiontemplateapis() {
			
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
			    Response response2 = httpreq.get("/designation");
			    Response response3 = httpreq.get("http://172.16.5.90:7798/api/JobDescriptionTemplate?plantId=1");
			    Response response4 = httpreq.get("/loghistory?id=23834");
			    Response response5 = httpreq.get("http://172.16.5.90:7798/api/JobDescriptionTemplate/GetBYId?plantId=1&Id=11");
			    
			    System.out.println(response1.getStatusLine());
			    System.out.println(response2.getStatusLine());
			    System.out.println(response3.getStatusLine());
			    System.out.println(response4.getStatusLine());
			    System.out.println(response5.getStatusLine());
			
		}
	}
