package jp.go.test.testapi.controller.api;

import jp.go.test.testapi.bean.TopicsJsonBean;
import jp.go.test.testapi.service.TopicsService;
import jp.go.test.testapi.service.interfaces.Asys02Service;
import jp.go.test.testapi.util.HeaderUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TopPageController {
    @Autowired
    Asys02Service asys02Service;

    @Autowired
    TopicsService topicsService;

    @GetMapping("/urgent-notice")
    public ResponseEntity<?> urgentNotice() {
        return ResponseEntity.ok().headers(HeaderUtil.headers()).body(asys02Service.getTopPage());
    }

    @GetMapping("/topics")
    public ResponseEntity<List<TopicsJsonBean>> getTopics() {
        return ResponseEntity.ok().headers(HeaderUtil.headers()).body(topicsService.getTopicsOverseas());
    }
}
