package jp.go.test.testapi.service;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.HttpPatch;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClientBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import jp.go.test.testapi.constans.Constans;
import jp.go.test.testapi.exception.MessageCheck;
import jp.go.test.testapi.exception.MessageData;
@Component
public class RestService {
	private static Environment environment;

    @Autowired
    public RestService(Environment environment) {
    	RestService.environment = environment;
    }

	private static Logger logger = LoggerFactory.getLogger(RestService.class);
	public static MessageCheck getTokenPostRest(String url, Map<String, String> header) throws Exception {
		URL obj = new URL(url);
		HttpURLConnection con = (HttpURLConnection) obj.openConnection();

		// set the request method
		con.setRequestMethod(Constans.POST);
		// set heeader
		header.forEach((key, value) -> {
			con.setRequestProperty(key, value);
		});

		// set the request body
		String body = Constans.GRANT_TYPE + Constans.CLIENT_CREDENTIALS + Constans.SCOPE + Constans.URN_OPC_IDM_MYSCOPES;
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
			String accessToken = (String) map.get(Constans.ACCESS_TOKEN);
			in.close();
			return new MessageCheck(Constans.TRUE, con.getResponseMessage(), accessToken);
		} else {
			return new MessageCheck(Constans.FALSE, con.getResponseMessage(), null);
		}
	}

	public static String getRest(String url, Map<String, String> header) throws Exception {
	    URL obj = new URL(url);
	    HttpURLConnection con = (HttpURLConnection) obj.openConnection();
	    con.setRequestMethod(Constans.GET);
	    // set header
	    header.forEach((key, value) -> {
			con.setRequestProperty(key, value);
		});
	    int responseCode = con.getResponseCode();
//	    System.out.println(Constans.RESPONSE_CODE + responseCode);

	    BufferedReader in;
	    if (responseCode == HttpURLConnection.HTTP_CREATED || responseCode == HttpURLConnection.HTTP_OK) {
	        in = new BufferedReader(new InputStreamReader(con.getInputStream()));
	    } else {
	        in = new BufferedReader(new InputStreamReader(con.getErrorStream()));
	    }

	    String inputLine;
	    StringBuilder response = new StringBuilder();

	    while ((inputLine = in.readLine()) != null) {
	        response.append(inputLine);
	    }
	    in.close();

	    return response.toString();
	}
	
	public static String putRest(String url, String content, Map<String, String> header) throws Exception {
		URL obj = new URL(url);
		HttpURLConnection con = (HttpURLConnection) obj.openConnection();

		con.setRequestMethod(Constans.PUT);

		header.forEach((key, value) -> {
			con.setRequestProperty(key, value);
		});
		con.setDoOutput(true);
		try (OutputStream os = con.getOutputStream()) {
			os.write(content.getBytes(StandardCharsets.UTF_8));
		}

		BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
		String response = in.lines().reduce("", (a, b) -> a + b);

		return response;
	}

	public static String postRest(String url, String content, Map<String, String> header) throws Exception {
		URL obj = new URL(url);
		HttpURLConnection con = (HttpURLConnection) obj.openConnection();

		con.setRequestMethod(Constans.POST);
		header.forEach((key, value) -> {
			con.setRequestProperty(key, value);
		});

		con.setDoOutput(true);
		try (OutputStream os = con.getOutputStream()) {
			os.write(content.getBytes(StandardCharsets.UTF_8));
		}

		int responseCode = con.getResponseCode();

		if (responseCode == HttpURLConnection.HTTP_UNAUTHORIZED ||responseCode == HttpURLConnection.HTTP_BAD_REQUEST) {
			// Read the error response from the error stream
			BufferedReader errorReader = new BufferedReader(new InputStreamReader(con.getErrorStream()));
			String line;
			StringBuilder errorResponse = new StringBuilder();

			while ((line = errorReader.readLine()) != null) {
				errorResponse.append(line);
			}

			errorReader.close();
			return errorResponse.toString();
		}
//		System.out.println(Constans.RESPONSE_CODE + responseCode);
		BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
		String line;
		StringBuilder response = new StringBuilder();

		while ((line = in.readLine()) != null) {
			response.append(line);
		}
		return response.toString();
	}

	public static String patchRest( String url, String content, Map<String, String> header) throws Exception {
		HttpClient httpClient = HttpClientBuilder.create().build();
		HttpPatch httpPatch = new HttpPatch(url);
		String proxyOciHost = environment.getProperty("env.proxy-oci-host");
		
//		System.out.println("proxyOciHost: " + proxyOciHost);
		
		if(!StringUtils.isBlank(proxyOciHost)) {
			Integer proxyOciPort = Integer.valueOf(environment.getProperty("env.proxy-oci-port"));
//			System.out.println("proxyOciPort: " + proxyOciPort);
			HttpHost proxy = new HttpHost(proxyOciHost, proxyOciPort);
			RequestConfig config = RequestConfig.custom().setProxy(proxy).build();
			httpPatch.setConfig(config);
		}
		
		header.forEach((key, value) -> {
			httpPatch.setHeader(key, value);
		});
		httpPatch.setEntity(new StringEntity(content));

		HttpResponse response = httpClient.execute(httpPatch);
		int responseCode = response.getStatusLine().getStatusCode();
		BufferedReader in = new BufferedReader(new InputStreamReader(response.getEntity().getContent()));
		String resultResponse = in.lines().reduce("", (a, b) -> a + b);
		return resultResponse;
}
	
	public static String getLoginTokenPostRest(String url, String loginClientId, String loginClientSecret,
			String data) throws IOException {
		
			URL obj = new URL(url);
			HttpURLConnection con = (HttpURLConnection) obj.openConnection();

			// set the request method
			con.setRequestMethod(Constans.POST);

			String userCredentials = loginClientId + Constans.STRING2 + loginClientSecret;
			String basicAuth = Constans.BASIC
					+ Base64.getEncoder().encodeToString(userCredentials.getBytes(StandardCharsets.UTF_8));
			con.setRequestProperty(Constans.AUTHORIZATION, basicAuth);

			// set the content type
			con.setRequestProperty(Constans.CONTENT_TYPE, Constans.APPLICATION_X_WWW_FORM_URLENCODED);
			// set language header
			con.setRequestProperty(Constans.ACCEPT_LANGGUAGE ,Constans.JA);

			// set the request body
			String body = Constans.GRANT_TYPE + Constans.URN_IETF_PARAMS_OAUTH_GRANT_TYPE_JWT_BEARER + Constans.SCOPE
					+ Constans.URN_OPC_IDM_MYSCOPES_OFFLINE_ACCESS + Constans.ASSERTION + data;
			con.setDoOutput(true);
			try (OutputStream os = con.getOutputStream()) {
				os.write(body.getBytes(StandardCharsets.UTF_8));
			}
			BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
			String response = in.lines().reduce("", (a, b) -> a + b);
			return response;
	}

	public static MessageData dropUserDeleteRest(String urlDelete, Object token) throws IOException {
		URL obj = new URL(urlDelete);
		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
		con.setRequestMethod("DELETE");

		con.setRequestProperty(Constans.AUTHORIZATION, Constans.BEARER + token);
		con.setRequestProperty(Constans.CONTENT_TYPE, Constans.APPLICATION_JSON);
		con.setRequestProperty(Constans.ACCEPT_LANGGUAGE ,Constans.JA);
		int responseCode = con.getResponseCode();
		MessageData mess = new MessageData();
//		System.out.println(Constans.RESPONSE_CODE + responseCode);
		if (responseCode == HttpURLConnection.HTTP_NO_CONTENT) {
			mess.setSuccess(Constans.TRUE);
			mess.setMessage(Constans.USER_DELETED_SUCCESSFULLY);
			return mess;
		}
		if (responseCode == HttpURLConnection.HTTP_BAD_REQUEST) {
			mess.setSuccess(Constans.FALSE);
			mess.setMessage(
					Constans.USER_IS_CURRENTLY_REFERENCED);
			return mess;
		}
		mess.setSuccess(Constans.FALSE);
		mess.setMessage(con.getResponseMessage() + Constans.PLEASE_LOG_OUT);
		return mess;
	}

}
