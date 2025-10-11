package jp.go.test.testapi.controller.api;

import java.util.Map;

import jp.go.test.testapi.util.HeaderUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jp.go.test.testapi.exception.MessageCheck;
import jp.go.test.testapi.exception.MessageData;
import jp.go.test.testapi.service.OICService;

@RestController
public class PasswordController {

	@Autowired
	OICService authenticationService;

	@PostMapping("/users/{userId}/check-otp")
	public ResponseEntity<?> verifyMFACoe(@RequestBody Map<String, Object> data,
			@PathVariable(name = "userId") String userId) throws Exception {
		MessageCheck accessTokenRegister = authenticationService.accessTokenRegister();
		MessageData resultVerifyMFACode = authenticationService.checkMFACode(accessTokenRegister.getData(), data,
				userId);
		return ResponseEntity.ok().headers(HeaderUtil.headers()).body(resultVerifyMFACode);
	}

	@PostMapping("/users/{userId}/change-password")
	public ResponseEntity<?> changePassword(@PathVariable(name = "userId") String userId,
			@RequestBody Map<String, Object> data) throws Exception {		
		return ResponseEntity.ok().headers(HeaderUtil.headers())
				.body(authenticationService.changePassword(userId, data));
	}

	@PostMapping("/users/send-otp")
	public ResponseEntity<?> sendOTPCode(@RequestBody Map<String, Object> data) throws Exception {
		MessageCheck accessTokenRegister = authenticationService.accessTokenRegister();
		MessageData ociUserId = authenticationService.ociUserId(data, accessTokenRegister.getData());
		return ResponseEntity.ok().headers(HeaderUtil.headers()).body(authenticationService.sentOtp(ociUserId, accessTokenRegister.getData()));
	}

	@PostMapping("/users/{userId}/update-password")
	public ResponseEntity<?> updatePassword(@PathVariable(name = "userId") String userId,
			@RequestBody Map<String, Object> data) throws Exception {
		MessageCheck accessTokenRegister = authenticationService.accessTokenRegister();
		return ResponseEntity.ok().headers(HeaderUtil.headers())
				.body(authenticationService.resetPassword(userId, data, accessTokenRegister.getData()));
	}
}
