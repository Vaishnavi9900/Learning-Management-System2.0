package com.basic;

import org.json.simple.JSONObject;

import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.DecodedJWT;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TokenManager extends propertiesUtils
	{
		
		  private static String token;
		    private static long expiryTime;

		    public static String getToken() {
		        if (token == null || System.currentTimeMillis() > expiryTime) {
		            generateToken();
		        }
		        return token;
		    }

		    private static void generateToken() {

		        propertiesUtils prop = new propertiesUtils();
		        RestAssured.baseURI = prop.geturl();

		        JSONObject req = new JSONObject();
		        req.put("loginId", "888888");
		        req.put("password", "12");

		        Response response =
		            RestAssured.given()
		                .contentType("application/json")
		                .accept("application/json")
		                .header("userid", "1583")
		                .header("roleid", "3")
		                .header("departmentid", "2")
		                .header("plantid", "1")
		                .header("origin", "http://172.16.5.90:7799")
		                .header("referer", "http://172.16.5.90:7799/")
		                .body(req.toJSONString())
		                .post("/Login/authenticate");

		        response.then().statusCode(200);

		        // ✅ 1. Extract token
		        token = response.jsonPath().getString("data.token");

		        // ✅ 2. Decode JWT to get expiry
		        DecodedJWT jwt = JWT.decode(token);
		        expiryTime = jwt.getExpiresAt().getTime();

		        System.out.println("🔑 Token generated, expires at: " + jwt.getExpiresAt());
		    }

	}
