/*     Summary of file  to comment on:
 *     Modified date:  7/3/2024
 *     Corresponding : revert encrypt
 *     Description of change:
 *      - block code encrypt
 */
package jp.go.test.testapi.controller.api;

import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import jp.go.test.testapi.exception.MessageDataExpire;
import jp.go.test.testapi.util.HeaderUtil;
import lombok.extern.jackson.Jacksonized;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonObject;

import jp.go.test.testapi.constans.Constans;
import jp.go.test.testapi.exception.MessageCheck;
import jp.go.test.testapi.exception.MessageData;
import jp.go.test.testapi.service.OICService;

@RestController
public class AuthenticationController {

	@Autowired
	OICService authenticationService;

	@PostMapping("/users/check-email")
	public ResponseEntity<?> checkEmailExist(@RequestBody Map<String, Object> data) throws Exception {		
		MessageCheck accessTokenRegister = authenticationService.accessTokenRegister();	
		if(authenticationService.userDb(data,accessTokenRegister) != null) {
            return ResponseEntity.ok().headers(HeaderUtil.headers()).body(new MessageData(false,"This email address is already registered.", null));
        }			
		MessageData ociUserId = authenticationService.ociUserId(data, accessTokenRegister.getData());
		MessageData responseFactor = authenticationService.sentOtpSignUp( ociUserId, accessTokenRegister.getData());
		return ResponseEntity.ok().headers(HeaderUtil.headers()).body(responseFactor);
	}

	@PostMapping("/users/check-otp")
	public ResponseEntity<?> verifyMFACoeSignUp(@RequestBody Map<String, Object> data) throws Exception {
//		System.out.println("verifyMFACoeSignUp");
		MessageCheck accessTokenRegister = authenticationService.accessTokenRegister();		
		MessageData resultVerifyMFACode = authenticationService.checkMFACodeSignUp(accessTokenRegister.getData(), data);		
		return ResponseEntity.ok().headers(HeaderUtil.headers()).body(resultVerifyMFACode);
	}

	@PostMapping("/users/sign-up")
	public ResponseEntity<?> signUp(@RequestBody Map<String, Object> data) throws Exception {		
		MessageCheck accessTokenRegister = authenticationService.accessTokenRegister();	
		boolean checkUser = authenticationService.checkverifyOTPSignUp(data, accessTokenRegister.getData());
		if(!checkUser) {
			return ResponseEntity.ok().headers(HeaderUtil.headers())
					.                                     .body(new MessageCheck(false,"An unexpected error occurred. Please start the registration process from the beginning.",null));
		}
		return ResponseEntity.ok().headers(HeaderUtil.headers())
				.body(authenticationService.singUp( data, accessTokenRegister.getData()));
	}

	@PostMapping("/users/login")
	public ResponseEntity<MessageDataExpire> login(@RequestBody Map<String, Object> data) throws Exception {
		Map<String, Object> newData = new HashMap<>();
		newData.put("email",(String)data.get("email"));
		newData.put("password", (String)data.get("password"));
		MessageCheck tokenLogin = authenticationService.accessTokenLogin();
//		System.out.println(tokenLogin.getData());
		MessageData messageRequestState = authenticationService.startAuthentication(tokenLogin.getData());
				MessageCheck messageAuthnToken = authenticationService.getAuthnToken(newData, messageRequestState,
				tokenLogin.getData());
		MessageDataExpire messageAccessToken = authenticationService.login(data, messageAuthnToken);
		return  ResponseEntity.ok().headers(HeaderUtil.headers())
				.body(messageAccessToken);
	}
	
	@PostMapping("/users/logout")
	public ResponseEntity<?> logout()  {
//		MessageData infoUser = authenticationService.getInfoUserLogin(loginToken);
//		MessageData logout = authenticationService.logoutUser(infoUser.getData());
		return ResponseEntity.ok().headers(HeaderUtil.headers()).body(new MessageData (Constans.TRUE,"", Collections.emptyMap()));
	}

	@GetMapping("/")
	public ResponseEntity<?> test() {
		Map<String, Boolean> json = new HashMap<>();
		json.put("success", true);
		return ResponseEntity.ok().headers(HeaderUtil.headers()).body(json);
	}
	
	@PostMapping("/users/skipFactorVerification")
	@ResponseBody
	public Map<String, Object> skipFactorVerification(@RequestBody Map<String, Object> data) throws Exception {		
		MessageCheck accessTokenRegister = authenticationService.accessTokenRegister();	
		JsonObject responseFactor = authenticationService.skipFactorVerification(data, accessTokenRegister.getData());
		ObjectMapper mapper = new ObjectMapper();
		Map<String, Object> map = mapper.readValue(responseFactor.toString(), Map.class);
		return map;
	}
}
