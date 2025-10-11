package jp.go.test.testapi.controller;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import jp.go.test.testapi.bean.OshiKishuJsonBean;
import jp.go.test.testapi.service.OshiKishuService;

@RestController
public class RestOshiKishuController {

	Logger logger = LoggerFactory.getLogger(RestOshiKishuController.class);

	@Autowired
	OshiKishuService oshiKishuService;

	@PostMapping("/searchK/{userId}/{param}")
	public List<OshiKishuJsonBean> search(@PathVariable String userId, @PathVariable String param) {
		return oshiKishuService.search(param, userId);
	}

	@GetMapping("/searchK/{userId}/{param}")
	public List<OshiKishuJsonBean> getSearch(@PathVariable String userId, @PathVariable String param) {
		return this.search(userId, param);
	}

	@PostMapping("/listK/{userId}")
	public List<OshiKishuJsonBean> list(@PathVariable String userId) {
		return oshiKishuService.getList(userId);
	}

	@GetMapping("/listK/{userId}")
	public List<OshiKishuJsonBean> getList(@PathVariable String userId) {
		return this.list(userId);
	}

	@PostMapping("/registK/{userId}/{joccode}")
	public List<OshiKishuJsonBean> regist(@PathVariable String userId, @PathVariable String joccode) {
		oshiKishuService.regist(userId, joccode);
		return this.list(userId);
	}

	@GetMapping("/registK/{userId}/{joccode}")
	public List<OshiKishuJsonBean> getRegist(@PathVariable String userId, @PathVariable String joccode) {
		return this.regist(userId, joccode);
	}

	@PostMapping("/deleteK/{userId}/{joccode}")
	public List<OshiKishuJsonBean> delete(@PathVariable String userId, @PathVariable String joccode) {
		oshiKishuService.delete(userId, joccode);
		return this.list(userId);
	}

	@GetMapping("/deleteK/{userId}/{joccode}")
	public List<OshiKishuJsonBean> getDelete(@PathVariable String userId, @PathVariable String joccode) {
		return this.delete(userId, joccode);
	}

	@PostMapping("/deleteMultiK/{userId}/{joccode}")
	public List<OshiKishuJsonBean> deleteMulti(@PathVariable String userId, @PathVariable String joccode) {
		String[] blrArray = joccode.split("_");
		Arrays.stream(blrArray).forEach(e -> {
			oshiKishuService.delete(userId, e);
		});
		return this.list(userId);
	}

	@GetMapping("/deleteMultiK/{userId}/{joccode}")
	public List<OshiKishuJsonBean> getDeleteMulti(@PathVariable String userId, @PathVariable String joccode) {
		return this.deleteMulti(userId, joccode);
	}
}
