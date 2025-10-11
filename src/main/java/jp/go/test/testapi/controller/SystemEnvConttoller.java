package jp.go.test.testapi.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import jp.go.test.testapi.bean.SystemEnvJsonBean;
import jp.go.test.testapi.service.SystemEnvService;

@RestController
public class SystemEnvConttoller {
	Logger logger = LoggerFactory.getLogger(RestTopicsController.class);

	@Autowired
	SystemEnvService systemEnvService;

	@PostMapping("/sysEnv")
	public SystemEnvJsonBean env() {
		SystemEnvJsonBean jsonBean = new SystemEnvJsonBean();
		jsonBean.setAysy01(systemEnvService.getAsys01());
		jsonBean.setAysy02(systemEnvService.getAsys02());
		return jsonBean;
	}

	@GetMapping("/sysEnv")
	public SystemEnvJsonBean getEnv() {
		SystemEnvJsonBean jsonBean = new SystemEnvJsonBean();
		jsonBean.setAysy01(systemEnvService.getAsys01());
		jsonBean.setAysy02(systemEnvService.getAsys02());
		return jsonBean;
	}

}
