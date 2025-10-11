package jp.go.test.testapi.controller.api;

import java.util.HashMap;
import java.util.Map;

import jp.go.test.testapi.service.interfaces.AppUserService;
import jp.go.test.testapi.util.HeaderUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jp.go.test.testapi.constans.Constans;
import jp.go.test.testapi.exception.MessageCheck;
import jp.go.test.testapi.exception.MessageData;
import jp.go.test.testapi.service.OICService;

@RestController
public class UserController {

    @Autowired
    OICService authenticationService;
    AppUserService appUserService;

    public UserController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<?> getLoggedInUserInformation(@PathVariable(name = "userId") String userId) {

    	return ResponseEntity.ok().headers(HeaderUtil.headers()).body(authenticationService.getInfoUserLogin(userId));
    }
    
    @PostMapping("/users/{userId}/checkLogin")
    public ResponseEntity<?> checkLogin(@PathVariable(name = "userId") String userId, @RequestBody Map<String, Object> data) {

    	return ResponseEntity.ok().headers(HeaderUtil.headers()).body(authenticationService.checkLogin(userId,data));
    }
    
    @GetMapping("/users/{userId}/checkChangePass")
    public ResponseEntity<?> checkChangePass(@PathVariable(name = "userId") String userId) {
    	String userIdDb = userId.replace("%20", " ");
    	MessageCheck accessTokenRegister = authenticationService.accessTokenRegister();
        return ResponseEntity.ok().headers(HeaderUtil.headers()).body(authenticationService.checkChangePass(userIdDb,accessTokenRegister.getData()));
    }
    
    @GetMapping("/users/{userId}/checkChangeEmail")
    public ResponseEntity<?> checkChangeEmail(@PathVariable(name = "userId") String userId) {
    	String userIdDb = userId.replace("%20", " ");
    	MessageCheck accessTokenRegister = authenticationService.accessTokenRegister();
        return ResponseEntity.ok().headers(HeaderUtil.headers()).body(authenticationService.checkChangeEmail(userIdDb,accessTokenRegister.getData()));
    }

    @DeleteMapping("/users/{userId}")
    public ResponseEntity<?> dropUser(@PathVariable(name = "userId") String userId)
            throws Exception {
    	String userIdDb = userId.replace("%20", " ");
        MessageData responseInfo = authenticationService.getInfoUserLogin(userIdDb);
        MessageCheck accessTokenRegister = authenticationService.accessTokenRegister();
        return ResponseEntity.ok().headers(HeaderUtil.headers()).body(authenticationService.deleteUser(responseInfo, accessTokenRegister.getData()));
    }

    @PatchMapping("/users/{userId}")
    public ResponseEntity<?> updateUserInformation(@PathVariable(name = "userId") String userId, @RequestBody Map<String, Object> data) throws Exception {
    	String userIdDb = userId.replace("%20", " ");
    	MessageCheck accessTokenRegister = authenticationService.accessTokenRegister();
        return ResponseEntity.ok().headers(HeaderUtil.headers())
                .body(authenticationService.updateInfo(userIdDb, data, accessTokenRegister.getData()));
    }

	@PostMapping("/users/{userId}/notifications/update-setting")
    public ResponseEntity<?> settingNotification(
            @PathVariable(name = "userId") String userId,
            @RequestBody Map<String, Object> data) {
        Runnable backgroundTask = () -> {
            appUserService.notificationSetting(userId, data);
        };

        Thread backgroundThread = new Thread(backgroundTask);
        backgroundThread.start();
        return ResponseEntity.ok().headers(HeaderUtil.headers())
        		.body(new MessageData(Constans.TRUE, "", null));
    }

    @GetMapping("/users/{userId}/notifications/setting")
    public ResponseEntity<?> getAllsettingNotification(@PathVariable(name = "userId") String userId) {
    	String userIdDb = userId.replace("%20", " ");
        return ResponseEntity.ok().headers(HeaderUtil.headers()).body(appUserService.getAllNotificationSetting(userIdDb));
    }

    @GetMapping("/users/{userId}/ipat-list")
    public ResponseEntity<?> ipatList(@PathVariable(name = "userId") String userId) {
    	String userIdDb = userId.replace("%20", " ");
        return ResponseEntity.ok().headers(HeaderUtil.headers()).body(appUserService.getAllIpat(userIdDb));
    }

    @PostMapping("/users/{userId}/update-ipat")
    public ResponseEntity<?> updateIpat(@PathVariable(name = "userId") String userId, @RequestBody Map<String, Object> data) {
    	String userIdDb = userId.replace("%20", " ");
    	return ResponseEntity.ok().headers(HeaderUtil.headers()).body(appUserService.updateIpat(data, userIdDb));
    }

//    @GetMapping("/users")
//    public ResponseEntity<?> getAllUser() {
//        return ResponseEntity.ok().headers(HeaderUtil.headers()).body(appUserService.getAllUser());
//    }

    @GetMapping("/users/{userId}/notifications/count")
    public ResponseEntity<?> countNotification(@PathVariable(name = "userId") String userId) {
    	String userIdDb = userId.replace("%20", " ");
        return ResponseEntity.ok().headers(HeaderUtil.headers()).body(appUserService.countNotification(userIdDb));
    }

    @GetMapping("/users/{userId}/notifications")
    public ResponseEntity<?> listAllNotification(@PathVariable(name = "userId") String userId) {
    	String userIdDb = userId.replace("%20", " ");
        return ResponseEntity.ok().headers(HeaderUtil.headers()).body(appUserService.listAllNotification(userIdDb));
    }

    @GetMapping("/users/{userId}/notifications/{messageCode}")
    public ResponseEntity<?> detailNotification(@PathVariable(name = "userId") String userId, @PathVariable(name = "messageCode") String messageCode) {
    	String userIdDb = userId.replace("%20", " ");
    	return ResponseEntity.ok().headers(HeaderUtil.headers()).body(appUserService.getDetailNotification(userIdDb, messageCode));
    }

    @PostMapping("/users/{userId}/notifications/read")
    public ResponseEntity<?> readAll(@PathVariable(name = "userId") String userId) {
    	String userIdDb = userId.replace("%20", " ");
        return ResponseEntity.ok().headers(HeaderUtil.headers()).body(appUserService.readAll(userIdDb));
    }

    @GetMapping("/get_latest_event_date")
    public ResponseEntity<?> getLatestEventDate() {
    	return ResponseEntity.ok().headers(HeaderUtil.headers()).body(appUserService.findLatestEventDate());
    }
    
    @PostMapping("/users/{userId}/updateUmacaFlg")
    public ResponseEntity<?> updateUmacaFlg(@PathVariable(name = "userId") String userId, @RequestBody Map<String, Object> data) {
        return ResponseEntity.ok().headers(HeaderUtil.headers()).body(authenticationService.updateUmacaFlg(userId, data));
    }
    
	@PostMapping("/users/checkLogin")
	public ResponseEntity<MessageCheck> checkLogin(@RequestBody Map<String, Object> data) throws Exception {
		MessageCheck messageAccessToken = authenticationService.checkLogin(data);
		return  ResponseEntity.ok().headers(HeaderUtil.headers())
				.body(messageAccessToken);
	}
	
    @PostMapping("/users/latestLogin")
    public ResponseEntity<?> latestLogin(@RequestBody Map<String, Object> data) {
    	return ResponseEntity.ok().headers(HeaderUtil.headers()).body(authenticationService.latestLogin(data));
    }
}
