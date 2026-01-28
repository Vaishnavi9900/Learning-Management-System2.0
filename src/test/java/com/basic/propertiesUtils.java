package com.basic;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class propertiesUtils
	{
		public static Properties prop;

		public propertiesUtils() {
	        try {
	            prop = new Properties();
	            FileInputStream fis = new FileInputStream("src/test/resources/testdata.properties");
	            prop.load(fis);
	        } catch (IOException e) {
	            e.printStackTrace();
	            throw new RuntimeException("Failed to load properties file", e);
	        }
	    }
		
		public static String geturl() {
			
			String url = prop.getProperty("url");
			if(url!=null)
			return url;
			else 
				throw new RuntimeException("the url is not found in configured file ");	
		}

		public static String getbearertoken() {
			
			String bearertoken = prop.getProperty("bearertoken");
			if(bearertoken!=null)
			return bearertoken;
			else 
				throw new RuntimeException("the bearertoken is not found in configured file ");	
		}
	}
