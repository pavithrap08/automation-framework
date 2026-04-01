package com.tests.api;

import java.net.HttpURLConnection;
import java.net.URL;

public class AuthTests {

    public void validLogin() throws Exception {
        System.out.println("Starting API test...");

        URL url = new URL("https://jsonplaceholder.typicode.com/posts/1");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");

        int statusCode = connection.getResponseCode();
        System.out.println("Status code = " + statusCode);

        if (statusCode != 200) {
            throw new RuntimeException("API Test Failed. Expected 200 but got " + statusCode);
        }

        System.out.println("API Test Passed Successfully");
        connection.disconnect();
    }
}
