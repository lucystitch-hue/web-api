package jp.go.test.testapi.controller.api;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jp.go.test.testapi.exception.MessageHandle;
import jp.go.test.testapi.model.TokenManagement;
import jp.go.test.testapi.service.interfaces.NotificationService;
import jp.go.test.testapi.service.interfaces.TokenManagementService;

@RestController
public class ApiController {
    @Autowired
    TokenManagementService tokenManagementService;

    @PostMapping("/push-token")
    public ResponseEntity<MessageHandle> addTokenManagement(@RequestBody Map<String,String> data) {

        return tokenManagementService.create(data.get("userId"), data.get("tknNum"), data.get("uToken"));
    }

//    @GetMapping("/token-get-all")
//    public List<TokenManagement> getAllToken() {
//        return tokenManagementService.listAll();
//    }

    @DeleteMapping("/drop-token")
    public ResponseEntity dropToken(@RequestBody Map<String,String> data) {
        return tokenManagementService.delete(data);
    }
}
