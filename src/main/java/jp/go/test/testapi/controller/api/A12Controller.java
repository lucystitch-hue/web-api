package jp.go.test.testapi.controller.api;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jp.go.test.testapi.exception.MessageData;
import jp.go.test.testapi.exception.MessageHandle;
import jp.go.test.testapi.service.A12Service;
import jp.go.test.testapi.util.HeaderUtil;

@RestController
public class A12Controller {
	
	@Autowired
	A12Service a12Service;
	
	@GetMapping("/getRegistDate")
    public ResponseEntity<MessageData> addTokenManagement() {
        return ResponseEntity.ok().headers(HeaderUtil.headers()).body(a12Service.getRegistDate());
    }

}
