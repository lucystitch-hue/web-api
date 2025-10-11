/*     Summary of file  to comment on:
 *     Modified date:  18/10/2023
 *     Corresponding : none
 *     Description of change:
 *      - make sure condition if call request fail
 */

package jp.go.test.testapi.service;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import jp.go.test.testapi.constans.Constans;
import jp.go.test.testapi.exception.MessageCheck;
import jp.go.test.testapi.exception.MessageData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ResponseRestService {
	private static Logger logger = LoggerFactory.getLogger(ResponseRestService.class);
	public static MessageCheck responseGetAuthnToken(String response) {
		Gson gson = new Gson();
		// convert json to object
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
		Map<String, Object> data = new HashMap<>();
		if (jsonObject.has(Constans.AUTHN_TOKEN)) {
			String authnToken = jsonObject.get(Constans.AUTHN_TOKEN).getAsString();
			return new MessageCheck(Constans.TRUE, null, authnToken);
		} else {
			JsonArray cause = jsonObject.getAsJsonArray(Constans.CAUSE2);
			String key = "";
			for (JsonElement element : cause) {
			    JsonObject json = element.getAsJsonObject();
			     key = json.get("message").getAsString();
			}
			return new MessageCheck(Constans.FALSE, key, null);
		}
	}

	public static MessageData responseSendOTP(String response) {
		Gson gson = new Gson();
		// convert json to object
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
		Map<String, Object> data = new HashMap<>();
		if (jsonObject.has("requestId") && jsonObject.has(Constans.REQUEST_STATE)) {
			data.put("requestId", jsonObject.get("requestId").getAsString());
			data.put(Constans.REQUEST_STATE, jsonObject.get(Constans.REQUEST_STATE).getAsString());
			return new MessageData(Constans.TRUE, Constans.PLEASE_CHECK_YOUR_MAIL_TO_GET_THE_CODE, data);
		} else {
			JsonArray cause = jsonObject.getAsJsonArray(Constans.CAUSE2);
			String key = "";
			for (JsonElement element : cause) {
			    JsonObject json = element.getAsJsonObject();
			     key = json.get("message").getAsString();
			}
			return new MessageData(Constans.FALSE, key, null);
		}
	}
	
	public static MessageData responseUnlock(String response) {
		Gson gson = new Gson();
		// convert json to object
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
		if (jsonObject.has("locked") && jsonObject.get("locked").getAsString().equals("false")) {			
			return new MessageData(Constans.TRUE, "", Collections.emptyMap());
		} else {
			JsonArray cause = jsonObject.getAsJsonArray(Constans.CAUSE2);
			String key = "";
			for (JsonElement element : cause) {
			    JsonObject json = element.getAsJsonObject();
			     key = json.get("message").getAsString();
			}
			return new MessageData(Constans.FALSE, key, null);
		}
	}
	
	public static MessageData responseSendMail(String response) {
		Gson gson = new Gson();
		// convert json to object
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
		Map<String, Object> data = new HashMap<>();
		if (jsonObject.has(Constans.FACTOR_ID) && jsonObject.has(Constans.REQUEST_STATE)) {
			data.put(Constans.FACTOR_ID, jsonObject.get(Constans.FACTOR_ID).getAsString());
			data.put(Constans.REQUEST_STATE, jsonObject.get(Constans.REQUEST_STATE).getAsString());
			return new MessageData(Constans.TRUE, Constans.PLEASE_CHECK_YOUR_MAIL_TO_GET_THE_CODE, data);
		} else {
			JsonArray cause = jsonObject.getAsJsonArray(Constans.CAUSE2);
			String key = "";
			for (JsonElement element : cause) {
			    JsonObject json = element.getAsJsonObject();
			     key = json.get("message").getAsString();
			}
			return new MessageData(Constans.FALSE, key, data);
		}
	}
	
	public static JsonObject responseSendMailSkipFactor(String response) {
		Gson gson = new Gson();
		// convert json to object
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
			return jsonObject;
	}
	
	public static boolean checkMailexist(String response, String key) {
	    Gson gson = new Gson();
	    Map<String, Object> map = gson.fromJson(response, new TypeToken<Map<String, Object>>() {}.getType());
		int totalResults = ((Double) map.get(key)).intValue();
		if (totalResults == 0) {
			return true;
		}
		return false;  //true if =0
	}

	public static boolean checkMailVerify(String response) {
		Gson gson = new Gson();
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
		if(jsonObject
				.getAsJsonArray("Resources").size() == 0) {
			return false;
		}
		JsonElement verifiedElement = jsonObject
				.getAsJsonArray("Resources")
				.get(0)
				.getAsJsonObject()
				.getAsJsonArray("emails")
				.get(0)
				.getAsJsonObject()
				.get("verified");
		return verifiedElement.getAsBoolean(); //true if verified

	}

	public static boolean checkMailCompleteFlowSignUp(String response) {
		Gson gson = new Gson();
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
		return jsonObject.getAsJsonArray("Resources").get(0).getAsJsonObject().has("addresses");

	}

	public static String findUserId(String response) {
		Gson gson = new Gson();
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
		// Access the "id" field
		if(jsonObject.has("Resources")) {
			String id = jsonObject
				.getAsJsonArray("Resources")
				.get(0)
				.getAsJsonObject()
				.get(Constans.ID)
				.getAsString();
			return id;
		}
		return null;
		
	}

	public static MessageCheck responseUserId(String response) {
		Gson gson = new Gson();
		// convert json to object
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
		if (jsonObject.has(Constans.ID)) {
			String userId = jsonObject.get(Constans.ID).getAsString();
			return new MessageCheck(Constans.TRUE, Constans.USER + userId, userId);
		} else {
			String detail = jsonObject.get(Constans.DETAIL).getAsString();
			String status = jsonObject.get(Constans.STATUS).getAsString();
			return new MessageCheck(Constans.FALSE, Constans.ERROR + status + Constans.STRING + detail, null);
		}
	}

	public static MessageCheck responseChangPassWord(String response) {
		Gson gson = new Gson();
		// convert json to object
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
		if (jsonObject.has(Constans.ID)) {
			String userId = jsonObject.get(Constans.ID).getAsString();
			return new MessageCheck(Constans.TRUE, "Password has been successfully changed",
					Constans.USER + userId);
		} else {
			String detail = jsonObject.get(Constans.DETAIL).getAsString();
			String status = jsonObject.get(Constans.STATUS).getAsString();
			return new MessageCheck(Constans.FALSE, Constans.ERROR + status + Constans.STRING + detail, null);
		}
	}
	
	public static MessageData responseAcsessToken(String response) {
		Gson gson = new Gson();
		// convert json to object
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
		Map<String, Object> data = new HashMap<>();
		if (jsonObject.has(Constans.ACCESS_TOKEN)) {
			data.put(Constans.ACCESS_TOKEN, jsonObject.get(Constans.ACCESS_TOKEN).getAsString());
			data.put(Constans.EXPIRES_IN2, jsonObject.get(Constans.EXPIRES_IN).getAsString());
			data.put(Constans.REFRESH_TOKEN2, jsonObject.get(Constans.REFRESH_TOKEN).getAsString());
			return new MessageData(Constans.TRUE, Constans.LOGIN_SUCCESS, data);
		} else {

			return new MessageData(Constans.FALSE, Constans.EMAIL_OR_PASSWORD_IS_INCORRECT, null);
		}
	}
	
	public static MessageCheck responseUpdate(String response) {
		Gson gson = new Gson();
		// convert json to object
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
		if (jsonObject.has(Constans.ID)) {
			String userId = jsonObject.get(Constans.ID).getAsString();
			return new MessageCheck(Constans.TRUE, Constans.USER + userId + Constans.UPDATE_SUCCESSFULLY, Constans.USER + userId);
		}
		return new MessageCheck(Constans.FALSE, jsonObject.get(Constans.DETAIL).getAsString(), null);
	}

	public static MessageData responseVerifyCode(String response) {
		Gson gson = new Gson();
		// convert Json to object
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
		Map<String, Object> data = new HashMap<>();
		if (jsonObject.has(Constans.STATUS) && !jsonObject.get(Constans.STATUS).getAsString().equals("failed")) {
			return new MessageData(Constans.TRUE, "Success", data);
		} else {
			JsonArray cause = jsonObject.getAsJsonArray(Constans.CAUSE2);
			String errorValue = "";
			for (JsonElement element : cause) {
			    JsonObject json = element.getAsJsonObject();
			     errorValue = json.get("message").getAsString();
			}
			if(errorValue.contains("otpCode")){
				return new MessageData(Constans.FALSE, "Please enter authentication code.", data);
			}
			if(errorValue.contains("requestState")) {
				return new MessageData(Constans.FALSE, "Authentication code has expired. Please obtain authentication code again.", data);
			}
			if(errorValue.contains("Maximum number of 2-step verification attempts exceeded")) {
				return new MessageData(Constans.FALSE, "Passcode is invalid.", data);
			}
			if(errorValue.contains("Account is locked. Please contact the system administrator.")) {
				return new MessageData(Constans.FALSE, "Account is locked.", data);
			}
			if(errorValue.contains("requestId is invalid or has expired.")) {
				return new MessageData(Constans.FALSE, "Passcode is invalid.", data);
			}
			return new MessageData(Constans.FALSE, errorValue, data);
		}
	}
	
	public static MessageData getRestWithToken(String response, String key) {
		MessageData mess = new MessageData();
        Gson gson = new Gson();
        try {
            JsonObject jsonObject = gson.fromJson(response, JsonObject.class);

            if (jsonObject.has(key)) {
                mess.setSuccess(Constans.TRUE);
                mess.setMessage("Response successful");
                JsonObject result = new JsonObject();
                result.addProperty(key, jsonObject.get(key).getAsString());
                mess.setData(gson.fromJson(result, Map.class));
            } else {
                mess.setSuccess(Constans.FALSE);
                mess.setMessage("Response error");
            }
        } catch (NullPointerException e) {
            // Handle any exceptions during JSON parsing
            e.printStackTrace();
            return new MessageData(Constans.FALSE, "Please obtain a new token", Collections.emptyMap());
        }

        return mess;
		}

	public static String jsonPostRest(String email) {
		return "{\r\n" + "  \"schemas\": [\r\n" + "    \"urn:ietf:params:scim:schemas:core:2.0:User\"\r\n" + "  ],\r\n"
				+ "  \"name\": {\r\n" + "	\"familyName\": \"HorseRacing\"\r\n" + "  },\r\n" + " \"userName\": \"" + email
				+ "\",\r\n" + "\r\n" + "  \"emails\": [\r\n" + "	{\r\n" + "	  \"value\": \"" + email + "\",\r\n"
				+ "	  \"type\": \"work\",\r\n" + "	  \"primary\": true\r\n" + "	}\r\n" + "  ]  \r\n" + "}";
	}

	public static String contentPostRestMail(String method) {
		return "{\r\n" + " \"method\":\"" + method + "\",\r\n" + " \"skipFactorVerification\": false\r\n" + "}";
	}
	
	public static String contentPostRestMailSkipFactorVerification(String method) {
		return "{\r\n" + " \"method\":\"" + method + "\",\r\n" + " \"skipFactorVerification\": true\r\n" + "}";
	}
	
	public static String contentSendOtp(String userId) {
		return "{\r\n"
				+ "    \"userId\":\""+userId+"\",\r\n"
				+ "    \"userIdType\": \"USER_GUID\"\r\n"
				+ "}";
	}
	
	public static String contentUnlockUser(String userId) {
		return "{\r\n"
				+ "  \"schemas\": [\r\n"
				+ "    \"urn:ietf:params:scim:schemas:oracle:idcs:UserLockedStateChanger\"\r\n"
				+ "  ],\r\n"
				+ "  \"userId\": \""+userId+"\",\r\n"
				+ "  \"locked\": false\r\n"
				+ "}";
	}
	
	public static String contentLockUser(String userId) {
		return "{\r\n"
				+ "  \"schemas\": [\r\n"
				+ "    \"urn:ietf:params:scim:schemas:oracle:idcs:UserLockedStateChanger\"\r\n"
				+ "  ],\r\n"
				+ "  \"userId\": \""+userId+"\",\r\n"
				+ "  \"locked\": true\r\n"
				+ "}";
	}
	
	public static String contentPostRestCheckCodeSignUp(Object code, Object requestState) {
		return "{\r\n" + "    \"otpCode\": \"" + code + "\",\r\n" + "    \"requestState\": \"" + requestState + "\"\r\n"
				+ "}";
	}
	
	public static String contentPostRestCheckCode(Object code, Object requestState) {
		return "{\r\n"
				+ "    \"otpCode\": \""+code+"\",\r\n"
				+ "    \"requestState\": \""+requestState+"\"\r\n"
				+ "}";
	}

	public static String contentChangePass(Object newPassword, Object oldPassword) {
		return "{\r\n"
				+ "  \"oldPassword\": \""+oldPassword+"\",\r\n"
				+ "  \"password\": \""+newPassword+"\",\r\n"
				+ "  \"schemas\": [\r\n"
				+ "    \"urn:ietf:params:scim:schemas:oracle:idcs:MePasswordChanger\"\r\n"
				+ "  ]\r\n"
				+ "}";
	}

	public static String contentPatchRestUpdateUserInfor( String postalCode) {
		return "{\r\n" 
				+ "    \"schemas\": [\r\n" 
				+ "    \"urn:ietf:params:scim:api:messages:2.0:PatchOp\"\r\n"
				+ "  ],\r\n" 
				+ "  \"Operations\": [\r\n" 				
				+ "    {\r\n" 
				+ "      \"op\": \"replace\",\r\n" 
				+ "      \"path\": \"addresses\",\r\n"
				+ "      \"value\": [\r\n" 
				+ "        {\r\n" 
				+ "          \"type\": \"work\",\r\n"
				+ "          \"postalCode\": \"" + postalCode + "\"          \r\n" 
				+ "        }\r\n" 
				+ "      ]\r\n"
				+ "    }\r\n" 
				+ "  ]\r\n" 
				+ "}";
	}

	public static String contentPatchRestUpdateUserInforSignedUp( String postalCode) {
		return "{\r\n"
				+ "    \"schemas\": [\r\n"
				+ "    \"urn:ietf:params:scim:api:messages:2.0:PatchOp\"\r\n"
				+ "  ],\r\n"
				+ "  \"Operations\": [\r\n"
				+ "    {\r\n"
				+ "      \"op\": \"replace\",\r\n"
				+ "      \"path\": \"addresses\",\r\n"
				+ "      \"value\": [\r\n"
				+ "        {\r\n"
				+ "          \"type\": \"work\",\r\n"
				+ "          \"postalCode\": \"" + postalCode + "\"          \r\n"
				+ "        }\r\n"
				+ "      ]\r\n"
				+ "    }\r\n"
				+ "  ]\r\n"
				+ "}";
	}
	public static String contentChangeMail(String email, String password) {
		return"{\r\n"
				+ " \"schemas\": [\r\n"
				+ "    \"urn:ietf:params:scim:api:messages:2.0:PatchOp\"\r\n"
				+ "  ],\r\n"
				+ "  \"Operations\": [\r\n"
				+ "    {\r\n"
				+ "      \"op\": \"replace\",\r\n"
				+ "      \"path\": \"urn:ietf:params:scim:schemas:oracle:idcs:extension:me:User:currentPassword\",\r\n"
				+ "      \"value\": \""+password+"\"\r\n"
				+ "    },\r\n"
				+ "    {\r\n"
				+ "      \"op\": \"replace\",\r\n"
				+ "      \"path\": \"emails[type eq \\\"work\\\" and primary eq true]\",\r\n"
				+ "      \"value\": [\r\n"
				+ "        {\r\n"
				+ "          \"type\": \"work\",\r\n"
				+ "          \"primary\": true,\r\n"
				+ "          \"verified\": true,\r\n"
				+ "          \"value\": \""+email+"\"\r\n"
				+ "        }\r\n"
				+ "      ] \r\n"
				+ "    }\r\n"
				+ "  ]\r\n"
				+ ""
				+ "}";
	}

	public static String contentPostRestLogin(Object userName, Object passWord, Object requestState) {
		return "{  \r\n" + "   \"op\":\"credSubmit\",\r\n" + "   \"credentials\":{\r\n" + "      \"username\": \""
				+ userName + "\",\r\n" + "      \"password\": \"" + passWord + "\"\r\n" + "   },\r\n"
				+ "   \"requestState\":\"" + requestState + "\"\r\n" + "}";
	}

	public static MessageCheck responseVerifiedEmail(String meEmailVerified) {
		Gson gson = new Gson();
		// convert json to object
		JsonObject jsonObject = gson.fromJson(meEmailVerified, JsonObject.class);
		if (jsonObject.has("id")) {
			String userId = jsonObject.get("id").getAsString();
			return new MessageCheck(Constans.TRUE, null, userId);
		} else {
			String detail = jsonObject.get("detail").getAsString();			
			return new MessageCheck(Constans.FALSE, detail, null);
		}
	}

	public static MessageCheck checkUpdateEmail(String response) {
		Gson gson = new Gson();
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
		JsonArray resourcesArray = jsonObject.getAsJsonArray("Resources");

		if (resourcesArray.size() > 0) {
			JsonObject resourceObject = resourcesArray.get(0).getAsJsonObject();
			JsonArray emailsArray = resourceObject.getAsJsonArray("emails");

			if (emailsArray.size() > 0) {
				JsonObject emailObject = emailsArray.get(0).getAsJsonObject();
				if (emailObject.has("pendingVerificationData")) {
					return new MessageCheck(Constans.FALSE, "New email has not been updated", null);
				}

				String emailValue = emailObject.get("value").getAsString();
				return new MessageCheck(Constans.TRUE, "", emailValue);
			} else {
				return new MessageCheck(Constans.FALSE, "Email was not found.", null);
			}
		} else {
			return new MessageCheck(Constans.FALSE, "Resource was not found.", null);
		}
	}

	public static String contentChangeUserName(String email, String timeCurent) {
		return "{\r\n"
				+ "  \"schemas\": [\r\n"
				+ "    \"urn:ietf:params:scim:api:messages:2.0:PatchOp\"\r\n"
				+ "  ],\r\n"
				+ "  \"Operations\": [\r\n"
				+ "    {\r\n"
				+ "      \"op\": \"replace\",\r\n"
				+ "      \"path\": \"userName\",\r\n"
				+ "      \"value\": \""+email+"\"\r\n"
				+ "    },\r\n"
				+ "    {\r\n"
				+ "      \"op\": \"replace\",\r\n"
				+ "      \"path\": \"urn:ietf:params:scim:schemas:idcs:extension:custom:User:cuslastEmailSetDate\",\r\n"
				+ "      \"value\": \""+timeCurent+"\"\r\n"
				+ "    }\r\n"
				+ " ]\r\n"
				+ "}";
	}

	public static String contentGetInfoResetPassword(Object username) {
		return "{\r\n"
				+ "    \"userName\":  \""+username+"\",\r\n"
				+ "    \"schemas\": [\r\n"
				+ "        \"urn:ietf:params:scim:schemas:oracle:idcs:MePasswordRecoveryOptionRetriever\"\r\n"
				+ "    ]\r\n"
				+ "}";
	}

	public static MessageData responseGetInfoResetPass(String response) {
		JsonElement jsonElement = JsonParser.parseString(response);
		JsonObject jsonObject = jsonElement.getAsJsonObject();

		// Get the "options" array
		JsonArray optionsArray = jsonObject.getAsJsonArray("options");
		JsonObject firstOption = optionsArray.get(0).getAsJsonObject();
		String typeValue = firstOption.get("type").getAsString();
		String valueOptions = firstOption.get("value").getAsString();
		Map<String, Object> data = new HashMap<>();
		data.put("type", typeValue);
		data.put("value", valueOptions);
		return new MessageData(Constans.TRUE, "", data);
	}

	public static String contentRequestResetPass(String username, String type, String value) {
		return "{\r\n"
				+ "    \"userName\": \""+username+"\",\r\n"
				+ "    \"notificationType\": \""+type+"\",\r\n"
				+ "    \"notificationEmailAddress\": \""+value+"\",\r\n"
				+ "    \"userFlowControlledByExternalClient\": true,\r\n"
				+ "    \"schemas\": [\r\n"
				+ "        \"urn:ietf:params:scim:schemas:oracle:idcs:MePasswordResetRequestor\"\r\n"
				+ "    ]\r\n"
				+ "}";
	}

	public static MessageCheck responseRequestResetPass(String requestResetPass) {
		JsonObject jsonObject = JsonParser.parseString(requestResetPass).getAsJsonObject();
		if (!jsonObject.has("userToken")) {
			return new MessageCheck(Constans.FALSE, jsonObject.get("detail").getAsString(), null);
		}
		JsonObject userTokenObject = jsonObject.getAsJsonObject("userToken");
		String userTokenValue = userTokenObject.get("value").getAsString();
		return new MessageCheck(Constans.TRUE, "", userTokenValue);
	}

	public static MessageCheck responseGetUserTokens(String getUserTokens) {
		JsonObject jsonObject = JsonParser.parseString(getUserTokens).getAsJsonObject();
		if (!jsonObject.has("token")) {
			return new MessageCheck(Constans.FALSE, jsonObject.get("detail").getAsString(), null);
		}
		String token = jsonObject.get("token").getAsString();
		return new MessageCheck(Constans.TRUE, "", token);
	}

	public static String contentRecoveryFactorValidator(String tokenEmail) {
		return "{\r\n"
				+ "    \"schemas\": [\r\n"
				+ "        \"urn:ietf:params:scim:schemas:oracle:idcs:MePasswordRecoveryFactorValidator\"\r\n"
				+ "    ],\r\n"
				+ "    \"type\": \"email\",\r\n"
				+ "    \"emailToken\": \""+tokenEmail+"\"\r\n"
				+ "}";
	}

	public static MessageCheck responseRecoveryFactorValidator(String recoveryFactorValidator) {
		JsonObject jsonObject = JsonParser.parseString(recoveryFactorValidator).getAsJsonObject();
		if (!jsonObject.has("token")) {
			return new MessageCheck(Constans.FALSE, jsonObject.get("detail").getAsString(), null);
		}
		String token = jsonObject.get("token").getAsString();
		return new MessageCheck(Constans.TRUE, "", token);
	}

	public static String contentUpdatNewPassword(String tokenFromRecoveryFactorValidator, String newPassword) {
		return "{\r\n"
				+ "  \"token\": \""+tokenFromRecoveryFactorValidator+"\",\r\n"
				+ "  \"password\": \""+newPassword+"\",\r\n"
				+ "  \"schemas\": [\r\n"
				+ "    \"urn:ietf:params:scim:schemas:oracle:idcs:MePasswordResetter\"\r\n"
				+ "  ]\r\n"
				+ "}";
	}

	public static MessageCheck responseUpdatNewPassword(String updatNewPassword) {
		JsonObject jsonObject = JsonParser.parseString(updatNewPassword).getAsJsonObject();
		if (!jsonObject.has("id")) {
			return new MessageCheck(Constans.FALSE, jsonObject.get("detail").getAsString(), null);
		}
		String token = jsonObject.get("id").getAsString();
		return new MessageCheck(Constans.TRUE, "", token);
	}

	public static MessageCheck responseInfoUser(String infoUser) {
		JsonObject jsonObject = JsonParser.parseString(infoUser).getAsJsonObject();
		if (!jsonObject.has("urn:ietf:params:scim:schemas:idcs:extension:custom:User")) {			
			return new MessageCheck(Constans.TRUE, "", null);
		}
		String cuslastEmailSetDate = jsonObject
                .getAsJsonObject("urn:ietf:params:scim:schemas:idcs:extension:custom:User")
                .get("cuslastEmailSetDate")
                .getAsString();
		return new MessageCheck(Constans.FALSE, "", cuslastEmailSetDate);
	}

	public static MessageCheck getDateLocked(String response) {
		JsonObject jsonObject = JsonParser.parseString(response).getAsJsonObject();
        if(jsonObject.has("detail")) {
            return new MessageCheck(Constans.FALSE, jsonObject.get("detail").getAsString(), null);
        }
		if (!jsonObject
                .getAsJsonObject("urn:ietf:params:scim:schemas:oracle:idcs:extension:userState:User")
                .getAsJsonObject("locked").has("lockDate")) {			
			return new MessageCheck(Constans.FALSE, null, null);
		}
		String dateLocked = jsonObject
                .getAsJsonObject("urn:ietf:params:scim:schemas:oracle:idcs:extension:userState:User")
                .getAsJsonObject("locked")
                .get("lockDate")
                .getAsString();
		return new MessageCheck(Constans.TRUE, "", dateLocked);
	}

	public static String findLastSuccessfulSetDate(String response) {
		Gson gson = new Gson();
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class).getAsJsonArray("Resources").get(0)
				.getAsJsonObject();
		if (jsonObject.has("urn:ietf:params:scim:schemas:oracle:idcs:extension:passwordState:User")) {
			String lastSuccessfulSetDate = jsonObject.get("urn:ietf:params:scim:schemas:oracle:idcs:extension:passwordState:User")
					.getAsJsonObject().get("lastSuccessfulSetDate").getAsString();
			return lastSuccessfulSetDate;
		}
		return null;
	}

	public static String findCusLastEmailSetDate(String response) {
		Gson gson = new Gson();
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class).getAsJsonArray("Resources").get(0)
				.getAsJsonObject();
		if (jsonObject.has("urn:ietf:params:scim:schemas:idcs:extension:custom:User")) {
			String lastSuccessfulSetDate = jsonObject.get("urn:ietf:params:scim:schemas:idcs:extension:custom:User")
					.getAsJsonObject().get("cuslastEmailSetDate").getAsString();
			return lastSuccessfulSetDate;
		}
		return null;
		
	}

	public static String findCreateAt(String response) {
		Gson gson = new Gson();
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class).getAsJsonArray("Resources").get(0)
				.getAsJsonObject();
		if (jsonObject.has("meta")) {
			String createAt = jsonObject.get("meta")
					.getAsJsonObject().get("created").getAsString();
			return createAt;
		}
		return null;
	}

	public static String findlastModified(String response) {
		Gson gson = new Gson();
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class).getAsJsonArray("Resources").get(0)
				.getAsJsonObject();
		if (jsonObject.has("meta")) {
			String lastModified = jsonObject.get("meta")
					.getAsJsonObject().get("lastModified").getAsString();
			return lastModified;
		}
		return null;
	}

	public static String contentFactorsRemover(String userIdOCI) {
		return "{\r\n" + 
				"  \"user\": {\r\n" + 
				"    \"value\": \""+userIdOCI+"\"\r\n" + 
				"  },\r\n" + 
				"  \"schemas\": [\r\n" + 
				"    \"urn:ietf:params:scim:schemas:oracle:idcs:AuthenticationFactorsRemover\"\r\n" + 
				"  ]\r\n" + 
				"}";
	}

	public static String contentVerifierEmail(String newEmail, String oldEmail) {
		return "{\r\n" + 
				" \"userFlowControlledByExternalClient\":true,\r\n" + 
				"  \"email\": \""+newEmail+"\",\r\n" + 
				"  \"schemas\": [\r\n" + 
				"    \"urn:ietf:params:scim:schemas:oracle:idcs:MeEmailVerifier\"\r\n" + 
				"  ],\r\n" + 
				"  \"id\": \""+oldEmail+"\"\r\n" + 
				"}";
	}

	public static MessageCheck responseUserToken(String userToken) {
		Gson gson = new Gson();
		JsonObject jsonObject = gson.fromJson(userToken, JsonObject.class).getAsJsonObject();
		if (jsonObject.has("userToken")) {
			String userTokenValue = jsonObject.get("userToken")
					.getAsJsonObject().get("value").getAsString();
			return new MessageCheck(Constans.TRUE, "", userTokenValue);
		}
		String detailError = jsonObject.get("detail").getAsString();
		return new MessageCheck(Constans.FALSE, detailError, null);
	}

	public static MessageData tokenResponse(String tokenResponse) {
		Gson gson = new Gson();
		JsonObject jsonObject = gson.fromJson(tokenResponse, JsonObject.class).getAsJsonObject();
		Map<String, Object> data = new HashMap<>();
		if (jsonObject.has("token") && jsonObject.has("expiryTime")) {
			String userTokenValue = jsonObject.get("token").getAsString();
			String expiryTimeValue = jsonObject.get("expiryTime").getAsString();
			data.put("token", userTokenValue);
			data.put("expiryTime", expiryTimeValue);
			return new MessageData(Constans.TRUE, "", data);
		}
		String detailError = jsonObject.get("detail").getAsString();
		return new MessageData(Constans.FALSE, detailError, null);
	}

	public static String checkMailVerifyOTP(String response) {
		Gson gson = new Gson();
		JsonObject jsonObject = gson.fromJson(response, JsonObject.class);
		if(!jsonObject
				.getAsJsonArray("Resources")
				.get(0)
				.getAsJsonObject()
				.getAsJsonObject("urn:ietf:params:scim:schemas:oracle:idcs:extension:mfa:User").has("mfaStatus")) {
			return null;
		}
		String verifiedElement = jsonObject
				.getAsJsonArray("Resources")
				.get(0)
				.getAsJsonObject()
				.getAsJsonObject("urn:ietf:params:scim:schemas:oracle:idcs:extension:mfa:User")
				.get("mfaStatus").getAsString();
		return verifiedElement;

	}

	public static String contentPuthRestUpdatePass(String passWord) {
		return "{\r\n" + 
				"  \"password\": \""+passWord+"\",\r\n" + 
				"  \"schemas\": [\r\n" + 
				"    \"urn:ietf:params:scim:schemas:oracle:idcs:UserPasswordChanger\"\r\n" + 
				"  ]\r\n" + 
				"}";
	}

	public static MessageCheck responseUpdatePass(String statusUpdatePass) {
		Gson gson = new Gson();
		// convert json to object
		JsonObject jsonObject = gson.fromJson(statusUpdatePass, JsonObject.class);
		if (jsonObject.has(Constans.ID)) {
			String userId = jsonObject.get(Constans.ID).getAsString();
			return new MessageCheck(Constans.TRUE, Constans.USER + userId + Constans.UPDATE_SUCCESSFULLY, Constans.USER + userId);
		}
		return new MessageCheck(Constans.FALSE, jsonObject.get(Constans.DETAIL).getAsString(), null);
	}

	public static String contentPuthRestValidatePass(String passWord) {
		return "{\r\n" + 
				"  \"password\": \""+passWord+"\",\r\n" + 
				"  \"schemas\": [\r\n" + 
				"    \"urn:ietf:params:scim:schemas:oracle:idcs:UserPasswordValidator\"\r\n" + 
				"  ]\r\n" + 
				"}";
	}

	public static MessageCheck responseValidatePass(String statusValidatePass) {
	    Gson gson = new Gson();
	    // convert json to object
	    JsonObject jsonObject = gson.fromJson(statusValidatePass, JsonObject.class);
	    
	    if (!jsonObject.has("failedPasswordPolicyRules")) {
	        return new MessageCheck(Constans.TRUE, "", null);
	    }

	    JsonArray failedRulesArray = jsonObject.getAsJsonArray("failedPasswordPolicyRules");

	    if (failedRulesArray.size() > 0) {
	        JsonObject firstRule = failedRulesArray.get(0).getAsJsonObject();
	        if (firstRule.has("value")) {
	            String value = firstRule.get("value").getAsString();
	            return new MessageCheck(Constans.FALSE, value, null);
	        }
	    }

	    return new MessageCheck(Constans.TRUE, "", null);
	}

}
