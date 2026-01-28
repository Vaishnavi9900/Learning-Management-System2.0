package com.configurations;

import java.io.File;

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
public class InductionMaterial extends propertiesUtils
	{

		propertiesUtils prop = new propertiesUtils();
		
		@Test
		public void inductionmaterialupload() {
			
			ExtentTest test = ExtentTestNGListener.getTest();
			if(test == null) {
				
				throw new IllegalStateException(
						"ExtentTest is null. Check if ExtentTestNGListener is registered.");
			}
			
			RestAssured.baseURI = "http://172.16.5.90:7798";
			
			 // 1️⃣ JSON array as STRING
			String inductionDocumentsJson = "[\n" +
				    "  {\n" +
				    "    \"Name\": \"LMS-course.pdf\",\n" +
				    "    \"DepartmentId\": 1,\n" +
				    "    \"DepartmentName\": \"Information Technology\",\n" +
				    "    \"CreatedById\": 1583,\n" +
				    "    \"ModifiedById\": 1583,\n" +
				    "    \"PlantId\": 1,\n" +
				    "    \"active\": true,\n" +
				    "    \"enable\": true\n" +
				    "  }\n" +
				    "]";

		    Response response = RestAssured.given()
					.header("Authorization", "Bearer " + TokenManager.getToken())
					// .header("Content-Type", "application/json")
				        .header("Accept", "application/json")

				        // 🔑 REQUIRED BUSINESS HEADERS
				        .header("userid", "1583")
				        .header("roleid", "3")
				        .header("departmentid", "2")
				        .header("plantid", "1")
				        .header("origin", "http://172.16.5.90:7799")
				        .header("referer", "http://172.16.5.90:7799/")
			
			
			 // 2️⃣ JSON PART
		    .multiPart("inductionDocumentsJson", inductionDocumentsJson, "application/json")
            // 3️⃣ NORMAL FORM FIELD
            .multiPart("plantId", "1")

            // 4️⃣ FILES (repeatable)
            .multiPart("files", new File("C:\\Users\\Vaishnavi.T\\Downloads\\LMS-course.pdf"))
//            .multiPart("files", new File("src/test/resources/files/Employee Training.pdf"))
//            .multiPart("files", new File("src/test/resources/files/Handling of New Requirements in SAP.pdf"))
//            .multiPart("files", new File("src/test/resources/files/Overall Training (5).pdf"))

            .when()
            .post("/api/InductionTemplate/upload-multi")
            .then()
            .log().all()
            .extract().response();
		    response.then().statusCode(200);
		   // System.out.println(response.getStatusCode() == 200);
            
			  System.out.println("Status Line: " + response.getStatusLine());
			  System.out.println("Response Body: " + response.asString());
			
			
		}
		
		@Test
		public void inductionmaterialapis() {
			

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
			    Response response2 = httpreq.get("http://172.16.5.90:7798/api/InductionTemplate?plantId=1");
			    Response response3 = httpreq.get("/loghistory?id=23834");

			    System.out.println(response1.getStatusLine());
			    System.out.println(response2.getStatusLine());
			    System.out.println(response3.getStatusLine());
			
		}
	}
