package jp.go.test.testapi.service;

import java.io.*;
import java.net.*;
import java.nio.charset.*;
import java.util.*;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPatch;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClientBuilder;
public class ResponseGetRest {

	public static String getToken(String url,String clientId, String clientSecret) throws Exception {
	    URL obj = new URL(url);
	    HttpURLConnection con = (HttpURLConnection) obj.openConnection();

	    // set the request method
	    con.setRequestMethod("POST");

	    String userCredentials = clientId + ":" + clientSecret;
	    String basicAuth = "Basic " + Base64.getEncoder().encodeToString(userCredentials.getBytes(StandardCharsets.UTF_8));
	    con.setRequestProperty("Authorization", basicAuth);

	    // set the content type
	    con.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

	    // set the request body
	    String body = "grant_type=" + "client_credentials" + "&scope=" + "urn:opc:idm:__myscopes__";
	    con.setDoOutput(true);
	    try (OutputStream os = con.getOutputStream()) {
	        os.write(body.getBytes(StandardCharsets.UTF_8));
	    }

	    // get the response
	    int responseCode = con.getResponseCode();
	    if (responseCode == HttpURLConnection.HTTP_OK) {
	        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
	        String response = in.lines().reduce("", (a, b) -> a + b);
	        
	        Gson gson = new Gson();
	        Map<String, Object> map = gson.fromJson(response, Map.class);
	        String accessToken = (String) map.get("access_token");
	        in.close();
	        return accessToken;
	    } else {
	        return "Error: " + responseCode;
	    }
	}
	
	public static Map<String, Integer> getRest(String url, String token, String key) throws Exception {
		URL obj = new URL(url);
		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
		con.setRequestMethod("GET");

		con.setRequestProperty("Authorization", "Bearer " + token);
		con.setRequestProperty("Content-Type", "application/json");

		int responseCode = con.getResponseCode();
		System.out.println("Response Code : " + responseCode);
		Map<String, Integer> result = new HashMap<>();
		if (responseCode == HttpURLConnection.HTTP_CREATED || responseCode == HttpURLConnection.HTTP_OK) {
			BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
			String inputLine;
			StringBuilder response = new StringBuilder();

			while ((inputLine = in.readLine()) != null) {
				response.append(inputLine);
			}
			in.close();

			Gson gson = new Gson();
			Map<String, Object> map = gson.fromJson(response.toString(), new TypeToken<Map<String, Object>>() {
			}.getType());

			int totalResults = ((Double) map.get(key)).intValue();

			result.put(key, totalResults);
			return result;
		} else {
			result.put("Error", responseCode);
			return result;
		}
	}
	
	@SuppressWarnings("unused")
	public static Map<String,String> postRest(String url, String content, String token, List<String> key) throws Exception {
	    URL obj = new URL(url);
	    HttpURLConnection con = (HttpURLConnection) obj.openConnection();

	    con.setRequestMethod("POST");

	    con.setRequestProperty("Authorization", "Bearer " + token);
	    con.setRequestProperty("Content-Type", "application/json");

	    con.setDoOutput(true);
	    try (OutputStream os = con.getOutputStream()) {
	        os.write(content.getBytes(StandardCharsets.UTF_8));
	    }

	    int responseCode = con.getResponseCode();
	    System.out.println("Response Code : " + responseCode);
	    Map<String,String> result = new HashMap<>();
	    if (responseCode == HttpURLConnection.HTTP_CREATED || responseCode == HttpURLConnection.HTTP_OK) {
	        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
	        String response = in.lines().reduce("", (a, b) -> a + b);
	        
			Gson gson = new Gson();
			Map<String, Object> map = gson.fromJson(response, Map.class);			
			if (key.size() > 1) {
				
				key.forEach(itemKey->{
					result.put(itemKey, (String) map.get(itemKey));
				});
				
				return result;
			}
			if (key == null) {
				result.put("success", String.valueOf(responseCode));
				return result;
			}
			result.put(key.get(0), (String) map.get(key.get(0)));
			in.close();
			return result;
		} else {
			result.put("Error",String.valueOf(responseCode));
			return result;
	    }
	}
	
	public static Map<String,String> patchRest(String url, String content, String token, List<String> key) throws Exception {
	    HttpClient httpClient = HttpClientBuilder.create().build();
	    HttpPatch httpPatch = new HttpPatch(url);

	    httpPatch.setHeader("Authorization", "Bearer " + token);
	    httpPatch.setHeader("Content-Type", "application/json");

	    httpPatch.setEntity(new StringEntity(content));

	    HttpResponse response = httpClient.execute(httpPatch);
	    int responseCode = response.getStatusLine().getStatusCode();
	    System.out.println("Response Code : " + responseCode);
	    Map<String,String> result = new HashMap<>();
	    if (responseCode == HttpURLConnection.HTTP_CREATED || responseCode == HttpURLConnection.HTTP_OK) {
	        BufferedReader in = new BufferedReader(new InputStreamReader(response.getEntity().getContent()));
	        String resultResponse = in.lines().reduce("", (a, b) -> a + b);
	        
	        Gson gson = new Gson();
	        Map<String, Object> map = gson.fromJson(resultResponse, Map.class);
			if (key == null) {
				result.put("success", String.valueOf(responseCode));
				return result;
			}
			if (key.size() > 1) {
				key.forEach(itemKey -> {
					result.put(itemKey, (String) map.get(itemKey));
				});
				return result;
			}

	        result.put(key.get(0), (String) map.get(key.get(0)));
	        in.close();
	        return result;
	    } else {
	        result.put("Error",String.valueOf(responseCode));
	        return result;
	    }
	}
	
	public static String jsonPostRest(String familyName,String middleName, String givenName, String password, String email, String postalCode) {
		return "{\r\n"
				+ "  \"schemas\": [\r\n"
				+ "    \"urn:ietf:params:scim:schemas:core:2.0:User\"\r\n"
				+ "  ],\r\n"
				+ "  \"name\": {\r\n"
				+ "	\"familyName\": \""+familyName+"\",\r\n"
				+ "    \"givenName\": \""+givenName+"\",\r\n"
				+ "    \"middleName\": \""+middleName+"\"\r\n"
				+ "  },\r\n"
				+ " \"userName\": \""+email+"\",\r\n"
				+ " \"password\": \""+password+"\",\r\n"
				+ "  \"emails\": [\r\n"
				+ "	{\r\n"
				+ "	  \"value\": \""+email+"\",\r\n"
				+ "	  \"type\": \"work\",\r\n"
				+ "	  \"primary\": true\r\n"
				+ "	}\r\n"
				+ "  ],\r\n"
				+ "  \"addresses\":[\r\n"
				+ "      {\r\n"
				+ "          \"postalCode\": \""+postalCode+"\",\r\n"
				+ "          \"type\":\"work\"\r\n"
				+ "\r\n"
				+ "      }\r\n"
				+ "  ]\r\n"
				+ "}\r\n"
				+ "\r\n"
				+ "";
	}

	public static String contentPostRestMail(String method) {
		return "{\r\n" + " \"method\":\""+method+"\",\r\n" + " \"skipFactorVerification\": false\r\n" + "}";
	}
	
	public static String contentPostRestCheckCode(String code, String requestState ) {
		return "{\r\n" + "    \"otpCode\": \""+code+"\",\r\n"
				+ "    \"requestState\": \""+requestState+"\"\r\n"
				+ "}";
	}
	
}
