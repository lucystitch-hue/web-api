package jp.go.test.testapi.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import jp.go.test.testapi.bean.TopicsJsonBean;
import jp.go.test.testapi.service.TopicsService;

@RestController
public class RestTopicsController {

	Logger logger = LoggerFactory.getLogger(RestTopicsController.class);

	@Autowired
	TopicsService topicsService;

	@PostMapping("/topics/{systemdate}")
	public List<TopicsJsonBean> topics() {
		return topicsService.getTopics();
	}

	@GetMapping("/topics/{systemdate}")
	public List<TopicsJsonBean> getTopics() {
		return topicsService.getTopics();
	}

	@PostMapping("/oversea/{systemdate}")
	public List<TopicsJsonBean> overSea() {
		return topicsService.getOverSeas();
	}

	@GetMapping("/oversea/{systemdate}")
	public List<TopicsJsonBean> getOverSea() {
		return topicsService.getOverSeas();
	}

}
