package jp.go.test.testapi.service.interfaces;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import jp.go.test.testapi.exception.MessageHandle;
import jp.go.test.testapi.model.TokenManagement;

public interface TokenManagementService {
    List<TokenManagement> listAll();

    ResponseEntity<MessageHandle> create(String userId, String tknNum, String uToken);

    ResponseEntity delete(Map<String,String> data);

}
