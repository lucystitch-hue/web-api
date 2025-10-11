package jp.go.test.testapi.controller.api;

import java.util.Map;

import jp.go.test.testapi.util.HeaderUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import jp.go.test.testapi.constans.Constans;
import jp.go.test.testapi.constans.ConstansUser;
import jp.go.test.testapi.exception.MessageCheck;
import jp.go.test.testapi.exception.MessageData;
import jp.go.test.testapi.exception.MessageDataExpire;
import jp.go.test.testapi.model.AppUser;
import jp.go.test.testapi.service.OICService;

@RestController
public class EmailController {

	@Autowired
	OICService authenticationService;

	@PostMapping("/users/{userId}/request-change-email")
	public ResponseEntity<?>requestToChangeEmail(@PathVariable(name = "userId") String userId, @RequestBody Map<String, Object> data) throws Exception {
		MessageData messageData = authenticationService.requestToChangeEmail(userId, data);
		return ResponseEntity.ok().headers(HeaderUtil.headers()).body(messageData);
	}
}
