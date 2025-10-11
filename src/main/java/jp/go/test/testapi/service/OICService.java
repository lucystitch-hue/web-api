/*     Summary of file  to comment on:
 *     Modified date:  7/3/2024
 *     Corresponding : revert encrypt
 *     Description of change:
 *      - block code encrypt
 */

package jp.go.test.testapi.service;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import jp.go.test.testapi.constans.ConstansUser;
import jp.go.test.testapi.exception.MessageDataExpire;

import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.google.gson.JsonObject;

import jp.go.test.testapi.constans.Constans;
import jp.go.test.testapi.dao.AppUserRepository;
import jp.go.test.testapi.dto.AppUserDto;
import jp.go.test.testapi.exception.MessageCheck;
import jp.go.test.testapi.exception.MessageData;
import jp.go.test.testapi.model.AppUser;
import jp.go.test.testapi.util.HeaderUtil;

@Service
public class OICService {
	
	private static final String ADMIN_V1_USER_LOCKED_STATE_CHANGER = "/admin/v1/UserLockedStateChanger";

	private static final String USER_NAME = "userName";

	private static final String TOTAL_RESULTS = "totalResults";

	private static final String EMAIL_OR_PASSWORD_IS_INCORRECT = "Email address or password is incorrect!";

	private static final String NOT_FOUND_USER_ID = "User ID not found!";

	private static final String USER = "User: ";

	private static final String CHANGED_PASSWORD_SUCCESSFULLY = "Password changed successfully";

	private static final String OLD_PASS_WORD = "currentPassword";

	private static final String APPLICATION_JSON = "application/json";

	private static final String CONTENT_TYPE = "Content-Type";

	private static final String BEARER = "Bearer ";

	private static final String AUTHORIZATION = "Authorization";

	private static final String NEW_PASS_WORD = "newPassword";

	private static final String MFA_V1_REQUESTS2 = "/mfa/v1/requests/";

	private static final String REQUEST_ID = "requestId";

	private static final String MFA_V1_REQUESTS = "/mfa/v1/requests";

	private static final String EMPTY = "        ";

	@Autowired
	private ModelMapper mapper;

	@Autowired
	private AppUserRepository appUserDAO;
	
//    @Autowired
//    private AESService aes;
	@Autowired
	private SendEmailService sendEmailService;
	

	@Value(Constans.$_ENV_OCI_REGISTER_CLIENT_ID)
	private String registerClientId;

	@Value(Constans.$_ENV_OCI_REGISTER_CLIENT_SECRET)
	private String registerClientSecret;

	@Value(Constans.$_ENV_OCI_LOGIN_CLIENT_ID)
	private String loginClientId;

	@Value(Constans.$_ENV_OCI_LOGIN_CLIENT_SECRET)
	private String loginClientSecret;

	@Value(Constans.$_ENV_OCI_API_HOST)
	private String ociApiHost;

	private Logger logger = LoggerFactory.getLogger(OICService.class);
//	Map<String, Object> cache = new ConcurrentHashMap<>();
//	Map<String, Object> cacheTimeResetPass = new ConcurrentHashMap<>();
//	Map<String, Object> cacheTimeChangePass = new ConcurrentHashMap<>();
//	Map<String, Object> cacheTimeSendOTP = new ConcurrentHashMap<>();

	public Map<String, String> headerGetToken(){
		String userCredentials = registerClientId + Constans.STRING2 + registerClientSecret;
		String basicAuth = Constans.BASIC
				+ Base64.getEncoder().encodeToString(userCredentials.getBytes(StandardCharsets.UTF_8));
		Map<String, String> header = new HashMap<>();
		header.put(Constans.AUTHORIZATION, basicAuth);
		header.put(Constans.CONTENT_TYPE, Constans.APPLICATION_X_WWW_FORM_URLENCODED);
		header.put(Constans.ACCEPT_LANGGUAGE ,Constans.JA);
		return header;
	}

	public Map<String, String> header(String token){
		Map<String, String> header = new HashMap<>();
		header.put(Constans.AUTHORIZATION, Constans.BEARER + token);
		header.put(Constans.CONTENT_TYPE, Constans.APPLICATION_JSON);
		header.put(Constans.ACCEPT_LANGGUAGE ,Constans.JA);
		return header;
	}

	public MessageCheck accessTokenRegister() {
		try {
			String url = ociApiHost + Constans.OAUTH2_V1_TOKEN;
			return RestService.getTokenPostRest(url, headerGetToken());
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageCheck(Constans.FALSE, e.getMessage(), null);
		}
	}

	public boolean checkMailExist(String mail, String token) throws Exception {
		String emailEncode= URLEncoder.encode(mail, "UTF-8");
		String url = ociApiHost + Constans.ADMIN_V1_USERS_FILTER_USER_NAME_20EQ_20_22 + emailEncode + Constans._22;
		String key = TOTAL_RESULTS;
		String response = RestService.getRest(url, header(token));
		return ResponseRestService.checkMailexist(response, key);
	}

	public boolean checkMailCompleteFlowSignUp(String mail, String token) throws Exception {
		String emailEncode= URLEncoder.encode(mail, "UTF-8");
		String url = ociApiHost + Constans.ADMIN_V1_USERS_FILTER_USER_NAME_20EQ_20_22 + emailEncode + Constans._22;
		String response = RestService.getRest(url, header(token));
		return ResponseRestService.checkMailCompleteFlowSignUp(response);
	}

	public boolean checkMailVerify(String mail, String token) throws Exception {
		String emailEncode= URLEncoder.encode(mail, "UTF-8");
		String url = ociApiHost + Constans.ADMIN_V1_USERS_FILTER_USER_NAME_20EQ_20_22 + emailEncode + Constans._22;
		String response = RestService.getRest(url, header(token));
		return ResponseRestService.checkMailVerify(response);
	}
	public String findUserId(String mail, String token) throws Exception {
		String emailEncode= URLEncoder.encode(mail, "UTF-8");
		String url = ociApiHost + Constans.ADMIN_V1_USERS_FILTER_USER_NAME_20EQ_20_22 + emailEncode + Constans._22;
		String response = RestService.getRest(url, header(token));
		return ResponseRestService.findUserId(response);
	}
	
	public String checkMailVerifyOTP(String mail, String token) throws Exception {
		String emailEncode= URLEncoder.encode(mail, "UTF-8");
		String url = ociApiHost + Constans.ADMIN_V1_USERS_FILTER_USER_NAME_20EQ_20_22 + emailEncode + Constans._22;
		String response = RestService.getRest(url, header(token));
		return ResponseRestService.checkMailVerifyOTP(response);
	}
	
	public String findLastSuccessfulSetDate(String mail, String token) {
		try {
			String emailEncode = URLEncoder.encode(mail, "UTF-8");
			String url = ociApiHost + "/admin/v1/Users?attributes=urn:ietf:params:scim:schemas:oracle:idcs:extension:passwordState:User:lastSuccessfulSetDate&filter=emails.value+eq+%22" + emailEncode + Constans._22;
			String response = RestService.getRest(url, header(token));
			return ResponseRestService.findLastSuccessfulSetDate(response);
		} catch (Exception e) {
			return null;
		}

	}

    	 
	public AppUser userDb(Map<String, Object> data, MessageCheck accessTokenRegister) {
		String email = (String) data.get(ConstansUser.EMAIL2);   
		AppUser user = appUserDAO.findByEmailAndMsyFlag(ConstansUser.ACTIVE, email);
		if (user != null) {
			return user;
		}
		return null;
	}

	public MessageData ociUserId(Map<String, Object> data, String token) {
		try {
			String url = ociApiHost + Constans.ADMIN_V1_USERS;
			String email = (String) data.get(ConstansUser.EMAIL2);				
			String happyDay = (String) data.get("happyDay");
			Boolean checkMail = checkMailExist(email, token);
			AppUser appUser = appUserDAO.findByEmailAndMsyFlag(ConstansUser.ACTIVE, email);
			// check time reset pass			
			if(!StringUtils.isBlank(happyDay) && email !=null){
				if(appUser==null) {
					return new MessageData(Constans.FALSE, "User does not exist", null);
				}
				if(!happyDay.equals(appUser.getBirthday())) {
					return new MessageData(Constans.FALSE, "Incorrect birth date", null);
				}
			}
			
			Map<String, Object> userId = new HashMap<>();
			//if userOCI exist && userDB null
			if(!checkMail && appUser==null) {
	    		String userIdOCI = findUserId(email, token);
				String urlFactorsRemover = ociApiHost + "/admin/v1/AuthenticationFactorsRemover";
				RestService.postRest(urlFactorsRemover, ResponseRestService.contentFactorsRemover(userIdOCI), header(token));
				userId.put(ConstansUser.USER_ID, userIdOCI);
				userId.put("requirement", Constans.FACTOR_ID);
				return new MessageData(Constans.TRUE, "This is a new email", userId);
			}
			if (checkMail && appUser == null) {
				String response = RestService.postRest(url, ResponseRestService.jsonPostRest(email), header(token));
				MessageCheck responseReader = ResponseRestService.responseUserId(response);
				
				if(!responseReader.getSuccess()){
					if(responseReader.getMessage().contains("Error: 400")) {
						return new MessageData(Constans.FALSE, "Invalid email address format.",null);
					}
					return new MessageData(Constans.FALSE, responseReader.getMessage(),null);
				}
				userId.put(ConstansUser.USER_ID, responseReader.getData());
				userId.put("requirement", Constans.FACTOR_ID);
				return new MessageData(Constans.TRUE, "This is a new email", userId);
			}
			
			String userIdOCI = findUserId(email, token);
//			if(cacheTimeResetPass.containsKey(appUser.getUserId())) {
//		        Duration timeCreateAt = Duration.between((LocalDateTime)cacheTimeResetPass.get(appUser.getUserId()), LocalDateTime.now());
//		        if(timeCreateAt.getSeconds()>0) {
		        	String lastSuccessfulSetDate = findLastSuccessfulSetDate(email, token);
					Instant timestamp = Instant.parse(lastSuccessfulSetDate);
			        Duration duration = Duration.between(timestamp, Instant.now());
			        long hours = duration.toHours();
			        if(hours<24){		        	
			        	return new MessageData(Constans.FALSE, "Changes allowed once per day.\n" + "Please try again tomorrow", null);
			        }
//		        }
//			}	
			if (checkMailCompleteFlowSignUp(email, token) || checkMailVerify(email, token)) {
				userId.put(ConstansUser.USER_ID, userIdOCI);
				userId.put("requirement", Constans.REQUEST_ID);
				return new MessageData(Constans.TRUE, "Registration flow is not yet complete", userId);

			} 
			else {
				//if account not update info sign up
//				String response = RestService.postRest(url, ResponseRestService.jsonPostRest(email), header(token));
//				MessageCheck responseReader = ResponseRestService.responseUserId(response);
//				
//				if(!responseReader.getSuccess()){
//					return new MessageData(Constans.FALSE, responseReader.getMessage(),null);
//				}
//				userId.put(ConstansUser.USER_ID, responseReader.getData());
                userId.put(ConstansUser.USER_ID, userIdOCI);
				userId.put("requirement", Constans.FACTOR_ID);
				return new MessageData(Constans.TRUE, "This is a new email", userId);
			}
//			return new MessageData(Constans.TRUE, "User existed", userId);
		} catch (Exception e) {			
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageData sendOtpResquestId(String userId, String token) {
		try {
			String url = ociApiHost + MFA_V1_REQUESTS;
			String sendOTPResponse = RestService.postRest(url, ResponseRestService.contentSendOtp(userId.trim()),
					header(token));
			MessageData messageData = ResponseRestService.responseSendOTP(sendOTPResponse);
			if (messageData.getSuccess() == Constans.FALSE) {
                // get date locked user
                String userLocked = ociApiHost + Constans.ADMIN_V1_USERS2 + userId.trim();
                String response = RestService.getRest(userLocked, header(token));
                MessageCheck getDateLocked = ResponseRestService.getDateLocked(response);
                // parse time to make condition
                Instant givenTime = Instant.parse(getDateLocked.getData());
                // Calculate the time difference in minutes
                long timeDifferenceMinutes = ChronoUnit.MINUTES.between(givenTime, Instant.now());
                // if enough 30 minutes , resends OTP
                if (timeDifferenceMinutes >= 30) {
                    messageData = unlockUserResendOTP(userId, token);
                }else {
                	return new MessageData(Constans.FALSE, "Account is locked.", null);
                }
			}
			if (!userId.contains(EMPTY)) {
				userId += EMPTY;
			}
			messageData.getData().put(ConstansUser.USER_ID, userId);
			return messageData;
		} catch (Exception e) {
			logger.error( e.getMessage());
			return new MessageData(Constans.FALSE, "An unexpected error occurred. Please start new registration from the beginning.", null);
		}
	}

	public MessageData unlockUserResendOTP(String userId, String token) {
		try {
		 String url = ociApiHost + MFA_V1_REQUESTS;
	        // Unlock the user
	        MessageData responseUnlock = unlockUserLogin(userId, token);
//	        
	        if (responseUnlock.getSuccess() == Constans.FALSE) {
	            return responseUnlock;
	        }
	        // Send OTP request again
	        String sendOTPResponse = RestService.postRest(url, ResponseRestService.contentSendOtp(userId.trim()), header(token));
	        MessageData messageData = ResponseRestService.responseSendOTP(sendOTPResponse);
	        return messageData;
		} catch (Exception e) {
	        logger.error(e.getMessage());
	        return new MessageData(Constans.FALSE, e.getMessage(), null);
	    }
	}
	
	public MessageData unlockUserLogin(String userId, String token) {
		try {
		 String urlUnlockUser = ociApiHost + ADMIN_V1_USER_LOCKED_STATE_CHANGER;
	        // Unlock the user
	        String unlockUserResponse = RestService.postRest(urlUnlockUser, ResponseRestService.contentUnlockUser(userId.trim()), header(token));
	        MessageData responseUnlock = ResponseRestService.responseUnlock(unlockUserResponse);
	        
	            return responseUnlock;
		} catch (Exception e) {
	        logger.error(e.getMessage());
	        return new MessageData(Constans.FALSE, e.getMessage(), null);
	    }
	}
	
	public MessageData requestToChangeEmail(String userId, Map<String, Object> data) {
		try {
			String userIdDb = userId.replace("%20", " ");
			String newEmail = (String) data.get("newEmail");
			String password = (String) data.get("password");
			String msyFlag = ConstansUser.ACTIVE;
			
			// check fill new email
			if (StringUtils.isBlank(userIdDb) || StringUtils.isBlank(newEmail) || StringUtils.isBlank(password)) {
				return new MessageData(Constans.FALSE, "Please fill in required fields", null);
			}

			// get access Token Register
			MessageCheck accessTokenRegister = accessTokenRegister();
			String registerToken = accessTokenRegister.getData();
			
			//check new email by OCI
			Boolean checkMail = checkMailExist(newEmail, registerToken);
			
			if(!checkMail) {
				return new MessageData(Constans.FALSE, "This email already exists", null);
			}
			
			// find user need to change email
			AppUser a01 = userDB(userIdDb);
			
			if (a01 == null) {
				return new MessageData(Constans.FALSE, "User does not exist!", null);
			}
			
			if(!a01.getPassword().equals(password)) {
				return new MessageData(Constans.FALSE, "Password is incorrect", null);
			}
			
			// find user by email
			AppUser temp = appUserDAO.findByEmailAndMsyFlag(msyFlag, newEmail);
			
			if(temp != null) {
				if (temp.getUserId().equals(userIdDb)) {
					return new MessageData(Constans.FALSE, "New email must be different from current email.", null);
				}else {
					return new MessageData(Constans.FALSE, "This email is already registered", null);
				}
			}
			
			// Request OCI change email
			String url = ociApiHost + Constans.ADMIN_V1_ME;
			data.put(Constans.PASS_WORD, password);
			data.put(Constans.EMAIL2, a01.getEmail());
			// get accessToken login
			MessageCheck tokenLogin = accessTokenLogin();
			MessageData messageRequestState = startAuthentication(tokenLogin.getData());
			MessageCheck messageAuthnToken = getAuthnToken(data, messageRequestState, tokenLogin.getData());
			MessageDataExpire messageAccessToken = getAccessToken(messageAuthnToken);
			
			if (!messageAccessToken.isSuccess()) {
				return new MessageData(Constans.FALSE, messageAccessToken.getMessage(), null);
			}
			
			Object accessToken = messageAccessToken.getData().get(Constans.ACCESS_TOKEN);
			
			//request change email
			// reason is api OCI not resend email, it need remove pendingVerificationData when send new email
//			RestService.patchRest(url, ResponseRestService.contentChangeMail(a01.getEmail(), password),
//					header(accessToken.toString()));
			
			RestService.patchRest(url, ResponseRestService.contentChangeMail(newEmail, password),
					header(accessToken.toString()));
			//Set new email address and userName and start email verification #slide OCI 118
			
			String urlVerifier = ociApiHost + "/admin/v1/MeEmailVerifier";
			String userTokenResponse = RestService.putRest(urlVerifier, ResponseRestService.contentVerifierEmail(newEmail,a01.getEmail()), header(accessToken.toString()));
			MessageCheck dataUserToken = ResponseRestService.responseUserToken(userTokenResponse);			
			if(!dataUserToken.getSuccess()) {
				return new MessageData(Constans.FALSE, dataUserToken.getMessage(), null);
			}			
			String userTokenValue = dataUserToken.getData();
			
			String urlGetUserTokens= ociApiHost + "/admin/v1/UserTokens/"+ userTokenValue;
			
			String tokenResponse = RestService.getRest(urlGetUserTokens, header(registerToken));
			MessageData tokenData = ResponseRestService.tokenResponse(tokenResponse);
			
			Map<String, Object> sendEmail = sendEmailService.sendEmailFormat(newEmail,
					tokenData.getData().get("token").toString(),
					tokenData.getData().get("expiryTime").toString());
			Boolean success = (Boolean) sendEmail.get("success");
			String message = (String) sendEmail.get("message");
			if (!success) {
				return new MessageData(Constans.FALSE, message, null);
			}
			return new MessageData(Constans.TRUE, "Please check your new email", Collections.emptyMap());
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageData sentOtpSignUp(MessageData messageUserId, String token) {
		try {
			return dataSentEmail(messageUserId, token);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageData sentOtp(MessageData messageUserId, String token) {
		try {
			if(!messageUserId.getSuccess()) {
				return new MessageData(Constans.FALSE, messageUserId.getMessage(), null);
			}
			
			if(messageUserId.getData().get("requirement").equals(Constans.FACTOR_ID)) {
				return new MessageData(Constans.FALSE, "Email not found", null);
			}
			
			return dataSentEmail(messageUserId, token);			
			} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageData dataSentEmail(MessageData messageUserId, String token) {
		try {
			if (messageUserId == null) {
				return new MessageData(Constans.FALSE, "messageUserId is null", null);
            }
			if (!messageUserId.getSuccess()) {
				return messageUserId;
			}
			// requirement: factorId or requestId
			String requirement = (String) messageUserId.getData().get("requirement");
			if (requirement == null) {
				return new MessageData(Constans.FALSE, "Requirements are missing", null);
			}

			String userId = (String) messageUserId.getData().get(ConstansUser.USER_ID);
			if (Constans.FACTOR_ID.equals(requirement)) {
				String url = ociApiHost + Constans.MFA_V1_USERS + userId + Constans.FACTORS;

				String postMailResponse = RestService.postRest(url, ResponseRestService.contentPostRestMail("EMAIL"), header(token));
				MessageData mailResponseData = ResponseRestService.responseSendMail(postMailResponse);
				if (mailResponseData.getSuccess() == Constans.FALSE) {
					return new MessageData(Constans.FALSE, "Email not sent", null);
				}
				mailResponseData.getData().put(ConstansUser.USER_ID, userId);
				return mailResponseData;
			} else if (Constans.REQUEST_ID.equals(requirement)) {
				MessageData otpResponseData = sendOtpResquestId(userId, token);
				return otpResponseData;
			}

			return new MessageData(Constans.FALSE, "Invalid requirement value", null);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageData checkMFACodeSignUp(String token, Map<String, Object> data) {
		try {
			if (data.containsKey(REQUEST_ID)) {
				return checkMFACode(token, data,(String) data.get(ConstansUser.USER_ID));
			}

			String userId = (String) data.get(ConstansUser.USER_ID);
			String url = ociApiHost + Constans.MFA_V1_USERS + userId + Constans.FACTORS2
					+ data.get(Constans.FACTOR_ID);
			String urlFindEmail = ociApiHost + Constans.ADMIN_V1_USERS2 + userId;

			String response = RestService.getRest(urlFindEmail, header(token));

			MessageData getEmail = ResponseRestService.getRestWithToken(response, USER_NAME);

			if (!getEmail.getSuccess()) {
				return getEmail;
			}
			
			String dataCheckCode = RestService.patchRest(url, ResponseRestService.contentPostRestCheckCodeSignUp(data.get(Constans.CODE), data.get(Constans.REQUEST_STATE)),
					header(token));
			MessageData messageData = ResponseRestService.responseVerifyCode(dataCheckCode);

			if (!messageData.getSuccess()) {
				return messageData;
			}

			messageData.getData().put(USER_NAME, (String) getEmail.getData().get(USER_NAME));
			messageData.getData().put(ConstansUser.USER_ID, data.get(ConstansUser.USER_ID));
			return messageData;
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}
//	Map<String,Integer> countTimes = new HashMap<>();
	public MessageData checkMFACode(String token, Map<String, Object> data, String userId) {
		try {
			String userIdDb = userId.replace("%20", " ");
			String url = ociApiHost + MFA_V1_REQUESTS2 + data.get(REQUEST_ID);
			String dataCheckCode = RestService.patchRest(url,
					ResponseRestService.contentPostRestCheckCode(data.get(Constans.CODE), data.get(Constans.REQUEST_STATE)),
					header(token));
			MessageData messageData = ResponseRestService.responseVerifyCode(dataCheckCode);
			
			Map<String, Object> mapDataCheckCode = messageData.getData();
			mapDataCheckCode.put(ConstansUser.USER_ID, userId);
			return messageData;
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageData singUp(Map<String, Object> data, String token) {
		try {
			String email = (String) data.get(ConstansUser.EMAIL2);
			String postcode = (String) data.get(ConstansUser.POSTCODE2);

			if (email.isEmpty()) {
				return new MessageData(Constans.FALSE, "Please enter email address", null);
			}
			if (postcode.isEmpty()) {
				return new MessageData(Constans.FALSE, "Please enter postal code", null);
			}

			String userId = findUserId(email, token);
			String url = ociApiHost + Constans.ADMIN_V1_USERS2 + userId;
			String passWord = (String) data.getOrDefault(Constans.PASSWORD2, null);

			// validate pass
			String urlValidatePass = ociApiHost + "/admin/v1/UserPasswordValidator/" + userId;
			String statusValidatePass = RestService.putRest(urlValidatePass, ResponseRestService.contentPuthRestValidatePass(passWord), header(token));
			MessageCheck checkValidatePass = ResponseRestService.responseValidatePass(statusValidatePass);
			if(!checkValidatePass.getSuccess()) {
				return new MessageData(Constans.FALSE, checkValidatePass.getMessage(), null);
			}else {
				// update pass
				String urlUpdatePass = ociApiHost + "/admin/v1/UserPasswordChanger/" + userId;
				 RestService.putRest(urlUpdatePass, ResponseRestService.contentPuthRestUpdatePass(passWord), header(token));
			}
			

			String status = RestService.patchRest(url, ResponseRestService.contentPatchRestUpdateUserInfor( postcode), header(token));
			MessageCheck check = ResponseRestService.responseUpdate(status);

            if (check.getSuccess() == Constans.TRUE) {
                AppUser findAppUser = userDB(userId + EMPTY);
                AppUser appUser = new AppUser();
                if (findAppUser != null) {
                    appUser = findAppUser;
                }else {
                	appUser.setUserId(userId);
                }
				appUser.setEmail(email);
				appUser.setPassword(passWord);
				appUser.setBirthday((String) data.getOrDefault(ConstansUser.BIRTHDAY, ""));
				appUser.setSex((String) data.getOrDefault(ConstansUser.SEX, ""));
				appUser.setJob((String) data.getOrDefault(ConstansUser.JOB, ""));
				appUser.setStartYear((String) data.getOrDefault(ConstansUser.START_YEAR, ""));
				appUser.setPostcode(postcode);
				appUser.setUserService((String) data.getOrDefault(ConstansUser.USER_SERVICE, ""));
				appUser.setUserReason((String) data.getOrDefault(ConstansUser.USER_REASON, ""));
				appUser.setUserDayOff((String) data.getOrDefault(ConstansUser.USER_DAY_OFF, ""));
				appUser.setUpdateTimestamp(LocalDateTime.now());
				appUser.setPushUmaWeight(ConstansUser.ON);
				appUser.setPushNews(ConstansUser.ON);
				appUser.setPushThisWeek(ConstansUser.ON);
				appUser.setPushYokuden(ConstansUser.ON);
				
                // new implement 13/3/2024
                appUser.setPushFavHarai(ConstansUser.ON);
                appUser.setPushFavJoc(ConstansUser.ON);
                appUser.setPushFavTokubetsu(ConstansUser.ON);
                appUser.setPushFavYokuden(ConstansUser.ON);
				
				appUser.setMsyFlag(ConstansUser.ACTIVE);
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
				appUser.setInitialYmd(LocalDateTime.now().format(formatter));
				appUser.setUpdateTimestamp(LocalDateTime.now());
				appUser.setUmacaFlg("0");
				appUserDAO.save(appUser);

				Map<String, Object> dataMap = new HashMap<>();
				dataMap.put(ConstansUser.USER_ID, appUser.getUserId()+EMPTY);
				dataMap.put(ConstansUser.BIRTHDAY, appUser.getBirthday());
				dataMap.put(ConstansUser.POSTCODE2, appUser.getPostcode());
				dataMap.put(ConstansUser.SEX, appUser.getSex());
				dataMap.put(ConstansUser.JOB, appUser.getJob());
				dataMap.put(ConstansUser.START_YEAR, appUser.getStartYear());
				dataMap.put(ConstansUser.USER_SERVICE, appUser.getUserService());
				dataMap.put(ConstansUser.USER_REASON, appUser.getUserReason());
				dataMap.put(ConstansUser.USER_DAY_OFF, appUser.getUserDayOff());
				dataMap.put(ConstansUser.USERKBN, appUser.getUserKbn());
				dataMap.put("createdDate", LocalDateTime.now());
				dataMap.put("updatedDate", appUser.getUpdateTimestamp());

				return new MessageData(Constans.TRUE, null, dataMap);
			}

			return new MessageData(Constans.FALSE, check.getMessage(), null);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageData updateInfo(String userId, Map<String, Object> data, String token) {
		try {
			String postcode = (String) data.get(ConstansUser.POSTCODE2);
			String birthday = (String) data.get(ConstansUser.BIRTHDAY);
			String sex = (String) data.get(ConstansUser.SEX);
			String job = (String) data.get(ConstansUser.JOB);
			String racingStartYear = (String) data.get(ConstansUser.START_YEAR);
			if (postcode.isEmpty()) {
				return new MessageData(Constans.FALSE, "Please enter postal code", null);
			}
			if (birthday.isEmpty()) {
				return new MessageData(Constans.FALSE, "Please enter birthday", null);
			}
			if (sex.isEmpty()) {
				return new MessageData(Constans.FALSE, "Please enter gender", null);
			}
			if (job.isEmpty()) {
				return new MessageData(Constans.FALSE, "Please fill in occupation", null);
			}
			if (racingStartYear.isEmpty()) {
				return new MessageData(Constans.FALSE, "Please enter racing start year", null);
			}
			// decode userId
			String userIdDb = userId.replace("%20", " ");
			String url = ociApiHost + Constans.ADMIN_V1_USERS2 + userIdDb.trim();
			String status = RestService.patchRest(url, ResponseRestService.contentPatchRestUpdateUserInforSignedUp(postcode), header(token));
			MessageCheck check = ResponseRestService.responseUpdate(status);

			if (check.getSuccess() == Constans.TRUE) {
				Optional<AppUser> appUser = appUserDAO.findById(userIdDb);
				if (!appUser.isPresent()) {
					return new MessageData(Constans.FALSE, "User not found in DB", null);
				}
				appUser.get().setBirthday(birthday);
				appUser.get().setSex(sex);
				appUser.get().setJob(job);
				appUser.get().setStartYear(racingStartYear);
				appUser.get().setPostcode(postcode);
				appUser.get().setUpdateTimestamp(LocalDateTime.now());
				appUserDAO.save(appUser.get());

				Map<String, Object> dataMap = new HashMap<>();
				dataMap.put(ConstansUser.USER_ID, userId);
				dataMap.put(ConstansUser.USERKBN, appUser.get().getUserKbn());
				dataMap.put(ConstansUser.BIRTHDAY, appUser.get().getBirthday());
				dataMap.put(ConstansUser.POSTCODE2, appUser.get().getPostcode());
				dataMap.put(ConstansUser.SEX, appUser.get().getSex());
				dataMap.put(ConstansUser.JOB, appUser.get().getJob());
				dataMap.put(ConstansUser.START_YEAR, appUser.get().getStartYear());
				dataMap.put(ConstansUser.USER_SERVICE, appUser.get().getUserService());
				dataMap.put(ConstansUser.USER_REASON, appUser.get().getUserReason());
				dataMap.put(ConstansUser.USER_DAY_OFF, appUser.get().getUserDayOff());
				dataMap.put("updatedDate", appUser.get().getUpdateTimestamp());

				return new MessageData(Constans.TRUE, null, dataMap);
			}

			return new MessageData(Constans.FALSE, check.getMessage(), null);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageCheck accessTokenLogin() {
		try {
			String url = ociApiHost + Constans.OAUTH2_V1_TOKEN;
			String userCredentials = loginClientId + Constans.STRING2 + loginClientSecret;
			String basicAuth = Constans.BASIC
					+ Base64.getEncoder().encodeToString(userCredentials.getBytes(StandardCharsets.UTF_8));
			Map<String, String> header = new HashMap<>();
			header.put(Constans.AUTHORIZATION, basicAuth);
			header.put(Constans.CONTENT_TYPE, Constans.APPLICATION_X_WWW_FORM_URLENCODED);
			return RestService.getTokenPostRest(url, header);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageCheck(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageData startAuthentication(String token) {
		try {
			String url = ociApiHost + Constans.SSO_V1_SDK_AUTHENTICATE_APP_NAME + loginClientId;
			String key = Constans.REQUEST_STATE;

			String response = RestService.getRest(url, header(token));
			return ResponseRestService.getRestWithToken(response, key);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageCheck getAuthnToken(Map<String, Object> data, MessageData requestStateData, String tokenLogin) {
		try {
			String url = ociApiHost + Constans.SSO_V1_SDK_AUTHENTICATE_APP_NAME + loginClientId;
			String tokenRegister = accessTokenRegister().getData();
			List<String> listKey = new ArrayList<>();
			listKey.add(Constans.AUTHN_TOKEN);
			Map<String, Object> requestState = requestStateData.getData();
			// check pass from DB
			AppUser appUser = appUserDAO.findByEmailNotDelete(ConstansUser.DELETED,String.valueOf(data.get("email")));
			if (appUser== null) {
				return new MessageCheck(Constans.FALSE,"The entered username or password is incorrect.", null);
			}
			
			String userIdOCI = appUser.getUserId().trim(); 
			String userLocked = ociApiHost + Constans.ADMIN_V1_USERS2 + userIdOCI;
			//check unlock user OCI
			String responseuserLocked = RestService.getRest(userLocked, header(tokenRegister));
			MessageCheck getDateLocked = ResponseRestService.getDateLocked(responseuserLocked);
			
            if (!getDateLocked.getSuccess() && getDateLocked.getMessage() != null) {
                return getDateLocked;
            }

			String response = RestService.postRest(url,
					ResponseRestService.contentPostRestLogin((String)data.get(ConstansUser.EMAIL2), (String)data.get(Constans.PASS_WORD),
							requestState.get(Constans.REQUEST_STATE)),
					header(tokenLogin));
			if (response == null) {
				return new MessageCheck(Constans.FALSE, "The entered username or password is incorrect.", null);
			}
			MessageCheck responseReader = ResponseRestService.responseGetAuthnToken(response);
			if(!responseReader.getSuccess()) {
				return new MessageCheck(Constans.FALSE, "The entered username or password is incorrect.", null);
			}
//			cache.remove(data.get(Constans.EMAIL2));
			return responseReader;
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageCheck(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageDataExpire getAccessToken(MessageCheck messageAuthnToken) {
		try {
			String url = ociApiHost + Constans.OAUTH2_V1_TOKEN;
			if (messageAuthnToken.getSuccess() == Constans.FALSE) {
				return new MessageDataExpire(
						messageAuthnToken.getSuccess(), null, messageAuthnToken.getMessage(),
						null);
			}
			// login OCI
			String accessToken = RestService.getLoginTokenPostRest(url, loginClientId, loginClientSecret, messageAuthnToken.getData());
			MessageData responseAcsessToken = ResponseRestService.responseAcsessToken(accessToken);
			return new MessageDataExpire(Constans.TRUE, null, null, responseAcsessToken.getData());
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageDataExpire(Constans.FALSE, "", e.getMessage(), null);
		}
	}
	public MessageDataExpire login(Map<String, Object> data, MessageCheck messageAuthnToken) {
		try{
		String url = ociApiHost + Constans.OAUTH2_V1_TOKEN;
		if(messageAuthnToken.getSuccess()==Constans.FALSE){
			return new MessageDataExpire(messageAuthnToken.getSuccess(),null,messageAuthnToken.getMessage(),null);
		}
		// login OCI
		RestService.getLoginTokenPostRest(url, loginClientId, loginClientSecret,
				messageAuthnToken.getData());

		AppUser appUser = appUserDAO.findByEmailNotDelete(ConstansUser.DELETED,String.valueOf(data.get("email")));
		if (appUser== null) {
			return new MessageDataExpire(Constans.FALSE,null, "User does not exist in database", null);
		}		
		// save last time login
        String timeLastLogin = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmm"));
		appUser.setLatestLogin(timeLastLogin);
		appUserDAO.save(appUser);
		
//		String expireAt = (String) resultOfResponse.getData().get("expiresIn");
		Map<String,Object> map = new HashMap<>();
		map.put(ConstansUser.USER_ID, appUser.getUserId());
		map.put(ConstansUser.USERKBN, appUser.getUserKbn());
		map.put(ConstansUser.BIRTHDAY, appUser.getBirthday());
		map.put(ConstansUser.EMAIL2, appUser.getEmail());
		map.put(ConstansUser.POSTCODE2, appUser.getPostcode());
		map.put(ConstansUser.SEX, appUser.getSex());
		map.put(ConstansUser.JOB, appUser.getJob());
		map.put(ConstansUser.START_YEAR, appUser.getStartYear());
		map.put(ConstansUser.USER_SERVICE, appUser.getUserService());
		map.put(ConstansUser.USER_REASON, appUser.getUserReason());
		map.put(ConstansUser.USER_DAY_OFF, appUser.getUserDayOff());
		map.put("iPatId1", appUser.getIpatId1());
		map.put("iPatPars1", appUser.getIpatPars1());
		map.put("iPatPass1", appUser.getIpatPass1());
		map.put("ysnFlg1", appUser.getYsnFlag1());
		map.put("iPatId2", appUser.getIpatId2());
		map.put("iPatPars2", appUser.getIpatPars2());
		map.put("iPatPass2", appUser.getIpatPass2());
		map.put("ysnFlg2", appUser.getYsnFlag2());

		return new MessageDataExpire(Constans.TRUE,Constans.EXPIRE_365_DAY,"",map);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageDataExpire(Constans.FALSE,"",e.getMessage(),null);
		}
	}

	public MessageData getInfoUserLogin(String userId) {
		try {
			String userIdDb = userId.replace("%20", " ");
			Optional<AppUser> optionalUser = appUserDAO.findById(userIdDb);
			if (!optionalUser.isPresent()) {
				return new MessageData(Constans.FALSE, "User not found", null);
			}

			AppUser appUser = optionalUser.get();
			if (!appUser.getMsyFlag().equals(ConstansUser.ACTIVE)) {
				return new MessageData(Constans.FALSE, "This user is not active or has been deleted", null);
			}

			AppUserDto appUserDto = mapper.map(appUser, AppUserDto.class);
			Map<String, Object> dataMap = new HashMap<>();
			dataMap.put(ConstansUser.USER_ID, userId);
			dataMap.put(ConstansUser.USERKBN, appUserDto.getUserKbn());
			dataMap.put(ConstansUser.BIRTHDAY, appUserDto.getBirthday());
			dataMap.put(ConstansUser.EMAIL2, appUserDto.getEmail());
			dataMap.put(ConstansUser.POSTCODE2, appUserDto.getPostcode());
			dataMap.put(ConstansUser.SEX, appUserDto.getSex());
			dataMap.put(ConstansUser.JOB, appUserDto.getJob());
			dataMap.put(ConstansUser.START_YEAR, appUserDto.getStartYear());
			dataMap.put(ConstansUser.USER_SERVICE, appUserDto.getUserService());
			dataMap.put(ConstansUser.USER_REASON, appUserDto.getUserReason());
			dataMap.put(ConstansUser.USER_DAY_OFF, appUserDto.getUserDayOff());
			dataMap.put("iPatId1", appUserDto.getIpatId1());
			dataMap.put("iPatPars1", appUserDto.getIpatPars1());
			dataMap.put("iPatPass1", appUserDto.getIpatPass1());
			dataMap.put("ysnFlg1", appUserDto.getYsnFlag1());
			dataMap.put("iPatId2", appUserDto.getIpatId2());
			dataMap.put("iPatPars2", appUserDto.getIpatPars2());
			dataMap.put("iPatPass2", appUserDto.getIpatPass2());
			dataMap.put("ysnFlg2", appUserDto.getYsnFlag2());

			return new MessageData(Constans.TRUE, null, dataMap);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, null, null);
		}
	}

	public MessageData deleteUser(MessageData data, String token) {
		try {
			if (data.getSuccess() == Constans.FALSE) {
				return new MessageData(Constans.FALSE, data.getMessage(), null);
			}
			boolean checkDelete= false;
			String userId = data.getData().get(ConstansUser.USER_ID).toString();
			String userIdDb = userId.replace("%20", " ");
			// url OCI delete user
			String urlDelete = ociApiHost + Constans.ADMIN_V1_USERS2 + userIdDb.trim() + Constans.FORCE_DELETE_TRUE;
			// get user has msyflag != 2 from db
			AppUser appUser = appUserDAO.findByEmailNotDelete(ConstansUser.DELETED,
					String.valueOf((String) data.getData().get(ConstansUser.USER_NAME)));
			if (appUser == null) {
				return new MessageData(Constans.FALSE, "User not found in DB", null);
			}
			
			appUser.setMsyFlag(ConstansUser.DELETED);
			appUserDAO.save(appUser);
			checkDelete = true;
			MessageData deleteUser = null;
			if (checkDelete) {
				deleteUser = RestService.dropUserDeleteRest(urlDelete, token);
				if (!deleteUser.getSuccess()) {
					appUser.setMsyFlag(ConstansUser.ACTIVE);
					appUserDAO.save(appUser);
					return new MessageData(Constans.FALSE, "A problem has occurred. Please try again.", null);
				}
			}
			
			return deleteUser;
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageData(Constans.FALSE, "A problem has occurred. Please try again.", null);
		}
	}

	public MessageCheck changePassword(String userId, Map<String, Object> data) {
		try {
			String userIdDb = userId.replace("%20", " ");
			String url = ociApiHost + "/admin/v1/MePasswordChanger";

			// get active user from DB
			AppUser appUser = userDB(userIdDb);
			if (appUser == null) {
				return new MessageCheck(Constans.FALSE, "User not found in DB", null);
			}
			if (!appUser.getPassword().equals((String) data.get(OLD_PASS_WORD))) {
				return new MessageCheck(Constans.FALSE, "Current password verification failed!", null);
			}
			if (appUser.getPassword().equals((String)data.get(NEW_PASS_WORD))) {
				return new MessageCheck(Constans.FALSE,
						Constans.THE_NEW_PASSWORD_MUST_BE_DIFFERENT_FROM_THE_CURRENT_PASSWORD, null);
			}
			data.put(Constans.PASS_WORD, appUser.getPassword());
			data.put(Constans.EMAIL2, appUser.getEmail());
			// get accessToken login
			MessageCheck tokenLogin = accessTokenLogin();
			MessageData messageRequestState = startAuthentication(tokenLogin.getData());
			MessageCheck messageAuthnToken = getAuthnToken(data, messageRequestState, tokenLogin.getData());
			MessageDataExpire messageAccessToken = getAccessToken(messageAuthnToken);
			// check accessToken
			if (!messageAccessToken.isSuccess()) {
				return new MessageCheck(Constans.FALSE, messageAccessToken.getMessage(), null);
			}
			Object accessToken = messageAccessToken.getData().get(Constans.ACCESS_TOKEN);
			// set header
			Map<String, String> header = new HashMap<>();
			header.put(AUTHORIZATION, BEARER + accessToken.toString());
			header.put(CONTENT_TYPE, APPLICATION_JSON);
			// change pass OCI
			String response = RestService.putRest(url,
					ResponseRestService.contentChangePass((String)data.get(NEW_PASS_WORD), appUser.getPassword()), header);
			MessageCheck resultMessage = ResponseRestService.responseChangPassWord(response);
			// check change not success
			if (!resultMessage.getSuccess()) {
				return new MessageCheck(Constans.FALSE, resultMessage.getMessage(), null);
			}
			// change pass DB
			appUser.setPassword((String)data.get(NEW_PASS_WORD));
			resultMessage.setData(userId);
			appUser.setUpdateTimestamp(LocalDateTime.now());
			appUserDAO.save(appUser);
//			cacheTimeResetPass.put(userId, LocalDateTime.now());
			return resultMessage;
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageCheck(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageCheck resetPassword(String userId, Map<String, Object> data, String token) {
		try {
			String userIdDb = userId.replace("%20", " ");	
            String newPassword = data.get(NEW_PASS_WORD).toString();
			// find user from DB
			AppUser appUser = userDB(userIdDb);
			// check user exist
			if (appUser == null) {
				return new MessageCheck(Constans.FALSE, NOT_FOUND_USER_ID, null);
			}
			if(newPassword.equals(appUser.getPassword())) {
				return new MessageCheck(Constans.FALSE, "The new password must be different from the old password.", null);
			}
			String username = appUser.getEmail();
			
			//Get information on password reset #slide 63 OCI.
			String urlGetInfoResetPassword = ociApiHost + "/admin/v1/MePasswordRecoveryOptionRetriever";
			String getInfoResetPassword = RestService
								.postRest(urlGetInfoResetPassword,
										ResponseRestService.contentGetInfoResetPassword(username),
										header(token));
			MessageData responseGetInfoResetPassword = ResponseRestService.responseGetInfoResetPass(getInfoResetPassword);
			String type = responseGetInfoResetPassword.getData().get("type").toString();
			String value = responseGetInfoResetPassword.getData().get("value").toString();
			
			//Request a password reset #slide 64 OCI.
			String urlRequestResetPass = ociApiHost + "/admin/v1/MePasswordResetRequestor";
			String requestResetPass = RestService
					.postRest(urlRequestResetPass,
							ResponseRestService.contentRequestResetPass(username, type, value),
							header(token));
			MessageCheck responseRequestResetPass = ResponseRestService.responseRequestResetPass(requestResetPass);
			if(!responseRequestResetPass.getSuccess()) {
				return new MessageCheck(Constans.FALSE,responseRequestResetPass.getMessage() , null);
			}
			
			// Get the user token using the response during the password reset request #slide 65 OCI.
			String urlGetUserTokens = ociApiHost + "/admin/v1/UserTokens/"+ responseRequestResetPass.getData();
			String getUserTokens = RestService
					.getRest(urlGetUserTokens, header(token));
			MessageCheck responseGetUserTokens = ResponseRestService.responseGetUserTokens(getUserTokens);
			if(!responseGetUserTokens.getSuccess()) {
				return new MessageCheck(Constans.FALSE,responseGetUserTokens.getMessage() , null);
			}
			String tokenEmail = responseGetUserTokens.getData();
			
			//Validate the user token obtained for password reset #slide 66 OCI.
			String urlRecoveryFactorValidator = ociApiHost + "/admin/v1/MePasswordRecoveryFactorValidator";
			String recoveryFactorValidator = RestService
					.postRest(urlRecoveryFactorValidator,
							ResponseRestService.contentRecoveryFactorValidator(tokenEmail),
							header(token));
			MessageCheck responseRecoveryFactorValidator = ResponseRestService.responseRecoveryFactorValidator(recoveryFactorValidator);
			if(!responseRecoveryFactorValidator.getSuccess()) {
				return new MessageCheck(Constans.FALSE,responseRecoveryFactorValidator.getMessage() , null);
			}
			String tokenFromRecoveryFactorValidator = responseRecoveryFactorValidator.getData();
			
			//Update your new password #slide 67 OCI.
			String urlUpdatNewPassword = ociApiHost + "/admin/v1/MePasswordResetter";
			String updatNewPassword = RestService
					.postRest(urlUpdatNewPassword,
							ResponseRestService.contentUpdatNewPassword(tokenFromRecoveryFactorValidator,newPassword),
							header(token));
			MessageCheck responseUpdatNewPassword = ResponseRestService.responseUpdatNewPassword(updatNewPassword);
			if(!responseUpdatNewPassword.getSuccess()) {
				return new MessageCheck(Constans.FALSE,responseUpdatNewPassword.getMessage() , null);
			}
			// update password DB
			appUser.setPassword(newPassword);
			appUser.setUpdateTimestamp(LocalDateTime.now());
			appUserDAO.save(appUser);
//			cacheTimeResetPass.put(userId, LocalDateTime.now());
			return new MessageCheck(responseUpdatNewPassword.getSuccess(), "Password reset was successful!", null);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageCheck(Constans.FALSE, e.getMessage(), null);
		}
	}
	
	public String meEmailVerified (String tokenEmail) {
		try {
			String tokenFix = tokenEmail.replace(" ", "+");
			String urlVerifyEmail = ociApiHost + "/admin/v1/MeEmailVerified";
			String content="{\r\n"
					+ "  \"token\": \""+tokenFix+"\",\r\n"
					+ "  \"schemas\": [\r\n"
					+ "    \"urn:ietf:params:scim:schemas:oracle:idcs:MeEmailVerified\"\r\n"
					+ "  ]\r\n"
					+ "}\r\n"
					+ "";
			MessageCheck accessTokenRegister = accessTokenRegister();
			String tokenRegister = accessTokenRegister.getData();
			
			// verify email OCI
			String meEmailVerified = RestService.postRest(urlVerifyEmail, content, header(tokenRegister));
			MessageCheck resultMessage = ResponseRestService.responseVerifiedEmail(meEmailVerified);
			String userId="";
			
			// check response verify mail
			if(!resultMessage.getSuccess()) {
				return resultMessage.getMessage();
			}
			
			// find user OCI
			userId = resultMessage.getData();
			String urlFindUSer = ociApiHost + "/admin/v1/Users?attributes=emails&filter=id+eq+%22"+userId+"%22";
			String response = RestService.getRest(urlFindUSer, header(tokenRegister));
			
			// check and get new email
			MessageCheck checkVerifyEmail = ResponseRestService.checkUpdateEmail(response); 
			if(!checkVerifyEmail.getSuccess()) {
				return checkVerifyEmail.getMessage();
			}
			
			// find user from db
			AppUser findAppUser = userDB(userId + EMPTY); // userId in DB has empty
			if (findAppUser == null) {
				return "UserId does not exist in database." ;
			}
			
			// update userName in OCI
			String urlChangeUserName = ociApiHost + "/admin/v1/Users/" + userId;
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd HH:mm:ss");
			String updateUserNameOCI = RestService.patchRest(urlChangeUserName, ResponseRestService.contentChangeUserName(
					checkVerifyEmail.getData(), LocalDateTime.now().format(formatter)), header(tokenRegister));
			
			//check response update userName
			MessageCheck check = ResponseRestService.responseUpdate(updateUserNameOCI);
			if (!check.getSuccess()) {
				return check.getMessage();
			}
			
			// update user to db
			findAppUser.setEmail(checkVerifyEmail.getData());
			findAppUser.setUpdateTimestamp(LocalDateTime.now());
			appUserDAO.save(findAppUser);
		} catch (Exception e) {
			return "Email address change failed";
		}
		return "Email update was successful";
		
	}
	
	public AppUser userDB(String idUser) {
		AppUser findAppUser = appUserDAO.findByIdAndMsyFlag(ConstansUser.ACTIVE, idUser);
		return findAppUser; 
	}

	public MessageData checkLogin(String userId, Map<String, Object> data) {
		try {
			String userIdDb = userId.replace("%20", " ");	
			String emailInput = data.get(Constans.EMAIL2).toString();
			String emailLogin = emailInput;
			// find user from DB
			AppUser appUser = userDB(userIdDb);
			// check user exist
			if (appUser == null) {
				return new MessageData(Constans.FALSE, "UserId does not exist in database.", null);
			}
			Map<String, Object> map = new HashMap<>();
			map.put(ConstansUser.USER_ID, userId);
			map.put(ConstansUser.USERKBN, appUser.getUserKbn());
			map.put(ConstansUser.BIRTHDAY, appUser.getBirthday());
			map.put(ConstansUser.EMAIL2, appUser.getEmail());
			map.put(ConstansUser.POSTCODE2, appUser.getPostcode());
			map.put(ConstansUser.SEX, appUser.getSex());
			map.put(ConstansUser.JOB, appUser.getJob());
			map.put(ConstansUser.START_YEAR, appUser.getStartYear());
			map.put(ConstansUser.USER_SERVICE, appUser.getUserService());
			map.put(ConstansUser.USER_REASON, appUser.getUserReason());
			map.put(ConstansUser.USER_DAY_OFF, appUser.getUserDayOff());
			map.put("iPatId1", appUser.getIpatId1());
			map.put("iPatPars1", appUser.getIpatPars1());
			map.put("iPatPass1", appUser.getIpatPass1());
			map.put("ysnFlg1", appUser.getYsnFlag1());
			map.put("iPatId2", appUser.getIpatId2());
			map.put("iPatPars2", appUser.getIpatPars2());
			map.put("iPatPass2", appUser.getIpatPass2());
			map.put("ysnFlg2", appUser.getYsnFlag2());
            if (emailLogin.equals(appUser.getEmail()) || emailInput.equals(appUser.getEmail())) {
				return new MessageData(Constans.TRUE, "", map);
			}
			return new MessageData(Constans.FALSE, "Please log in again", map);
		} catch (Exception e) {
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageData checkChangePass(String userId, String token) {
		try {
			String userIdDb = userId.replace("%20", " ");	
			// check time change pass
			AppUser a01 = userDB(userIdDb);
			if (a01 == null) {
				return new MessageData(Constans.FALSE, "User does not exist!", null);
			}
			String email = a01.getEmail();
//			if (cacheTimeResetPass.containsKey(userId)) {
//				Duration timeCreateAt = Duration.between((LocalDateTime) cacheTimeResetPass.get(a01.getUserId()),
//						LocalDateTime.now());
//				if (timeCreateAt.getSeconds() > 0) {
					String lastSuccessfulSetDate = findLastSuccessfulSetDate(email, token);
					Instant timestamp = Instant.parse(lastSuccessfulSetDate);
					Duration duration = Duration.between(timestamp, Instant.now());
					long hours = duration.toHours();
					if (hours < 24) {
						long timeWait = 24 - hours;
						return new MessageData(Constans.FALSE, "Please wait " + timeWait + " hours to change your password", null);
					}
//				}
//			}

			return new MessageData(Constans.TRUE, "OK", Collections.emptyMap());
		} catch (Exception e) {
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageData checkChangeEmail(String userId, String token) {
		// Check time change email
		try {
			String userIdDb = userId.replace("%20", " ");	
			AppUser a01 = userDB(userIdDb);
			if (a01 == null) {
				return new MessageData(Constans.FALSE, "User does not exist!", null);
			}
			String email = a01.getEmail();
			String emailEncode = URLEncoder.encode(email, "UTF-8");
			String url = ociApiHost + Constans.ADMIN_V1_USERS_FILTER_USER_NAME_20EQ_20_22 + emailEncode + Constans._22;
			String response = RestService.getRest(url, header(token));
			String timeChangeEmail = ResponseRestService.findCusLastEmailSetDate(response);
			if (!StringUtils.isBlank(timeChangeEmail)) {
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd HH:mm:ss");
				LocalDateTime cuslastEmailSetDate = LocalDateTime.parse(timeChangeEmail, formatter);
				Duration duration = Duration.between(cuslastEmailSetDate, LocalDateTime.now());
				// enough 24h to change email
				if (duration.toHours() < 24) {
					long waitingTime = 24 - duration.toHours();
					return new MessageData(Constans.FALSE, "Please wait an additional " + waitingTime + " hours to change your email address again", null);
				}
			}
			return new MessageData(Constans.TRUE, "OK", Collections.emptyMap());
		} catch (Exception e) {
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}

	public MessageData updateUmacaFlg(String userId, Map<String, Object> data) {
		try {
			String userIdDb = userId.replace("%20", " ");	
			if(!(data.get("umacaFlg") instanceof Integer)) {
				return new MessageData(Constans.FALSE, "umacaFlg data type must be numeric", null);
			}
			Integer umacaFlgInteger = (Integer) data.get("umacaFlg");
			String umacaFlgString = String.valueOf(umacaFlgInteger); 
			AppUser a01 = userDB(userIdDb);
			if (a01 == null) {
				return new MessageData(Constans.FALSE, "User does not exist!", null);
			}
			if(umacaFlgInteger>1 || umacaFlgInteger<0) {
				return new MessageData(Constans.FALSE, "umacaFlg data can only be 1 or 0", null);
			}
			a01.setUmacaFlg(umacaFlgString);
			a01.setUpdateTimestamp(LocalDateTime.now());
			a01 = appUserDAO.save(a01);
			Map<String, Object> results = new HashMap<>();
			results.put("userId", userId);
			results.put("umacaFlg", a01.getUmacaFlg());
			return new MessageData(Constans.TRUE, "", results);
			
		} catch (Exception e) {
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}		
	}

	public MessageCheck createTemporaryUser(MessageCheck accessTokenRegister, Map<String, Object> data) {
		Map<String, Object> dataTemporaryUser = new HashMap<>();
		try {
			Integer numberUserTemporary = (Integer) data.get("numberUserTemporary");
			int count = 0;
			for (int i = 0; i < numberUserTemporary; i++) {
				LocalDateTime time = LocalDateTime.now();
				DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");
				String formattedTime = time.format(outputFormatter);
				dataTemporaryUser.put(ConstansUser.EMAIL2, "tempUser" + formattedTime + "@mailinator.com");
				MessageData ociUserId = ociUserId(dataTemporaryUser, accessTokenRegister.getData());
				if (ociUserId.getSuccess()) {
					count++;
				}
			}
			return new MessageCheck(true, "Number of temporary created: " + count, null);
		} catch (Exception e) {
			return new MessageCheck(false, e.getMessage(), null);
		}
	}
	
	public MessageCheck checkLogin(Map<String, Object> data) {
		try{
		AppUser appUser = appUserDAO.findByEmailNotDelete(ConstansUser.DELETED,(String)data.get("email"));
		if (appUser== null) {
			return new MessageCheck(Constans.FALSE,"User does not exist in database","");
		}		
		if (!appUser.getPassword().equals((String)data.get("password"))) {
			return new MessageCheck(Constans.FALSE,"Incorrect password","");
		}	
		return new MessageCheck(true,"Success","");
		} catch (Exception e) {
			logger.error(e.getMessage());
			return new MessageCheck(Constans.FALSE,e.getMessage(),null);
		}
	}
	
	public boolean checkverifyOTPSignUp(Map<String, Object> data, String token) {
		String email = (String)data.get("email");
		try {
			if(checkMailVerifyOTP(email, token)!= null &&checkMailVerifyOTP(email, token).equals("ENROLLED")) {
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
}

	public JsonObject skipFactorVerification(Map<String, Object> data, String token) {
		try {
		String url = ociApiHost + Constans.MFA_V1_USERS + data.get("userId").toString().replace("%20", " ").trim() + Constans.FACTORS;

		String postMailResponse;
		
			postMailResponse = RestService.postRest(url, ResponseRestService.contentPostRestMailSkipFactorVerification("EMAIL"), header(token));
		
		return ResponseRestService.responseSendMailSkipFactor(postMailResponse);
		} catch (Exception e) {
			return null;
		}
		
	}

	public MessageCheck latestLogin(Map<String, Object> data) {
		try {
		String userIdDb = data.get("userId").toString().replace("%20", " ");	
		AppUser a01 = userDB(userIdDb);
		if (a01 == null) {
			return new MessageCheck(false, "User does not exist!", null);
		}
		String timeLastLogin = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmm"));
		a01.setLatestLogin(timeLastLogin);
		appUserDAO.save(a01);
		return new MessageCheck(true,"","");
		} catch (Exception e) {
			return new MessageCheck(false,e.getMessage(),"");
		}
	}
}
