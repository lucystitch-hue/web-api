package jp.go.test.testapi.controller;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import jp.go.test.testapi.bean.UserJsonBean;

@RestController
public class RestLoginController {
	
	Logger logger = LoggerFactory.getLogger(RestLoginController.class);
	
	@GetMapping("/login/{user}")
	public List<UserJsonBean> getUserInfo(@PathVariable String user) {
		UserJsonBean bean = new UserJsonBean();
		if (user.startsWith("9")) {
			bean.setSiteUserId("16110000");
			bean.setParsNo("9999");
			bean.setPinCode("9999");
		} else {
			bean.setSiteUserId("62480000");
			bean.setParsNo("9999");
			bean.setPinCode("1234");
		}
		bean.setNumOfTopics("10");
		List<String> memories = new ArrayList<>();
		memories.add("12345");
		memories.add("23456");
		memories.add("77777");
		bean.setMemories(memories);
		
		List<UserJsonBean> returnList = new ArrayList<>();
		returnList.add(bean);
		return returnList;
	}

}
