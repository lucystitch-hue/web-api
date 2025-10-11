package jp.go.test.testapi.controller;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import jp.go.test.testapi.bean.OshiUmaJsonBean;
import jp.go.test.testapi.bean.OshiUmaRankingJsonBean;
import jp.go.test.testapi.service.OshiUmaService;

@RestController
public class RestOshiUmaController {

	Logger logger = LoggerFactory.getLogger(RestOshiUmaController.class);

	@Autowired
	OshiUmaService oshiUmaService;

	@PostMapping("/searchU/{userId}/{bna}/{opt}/{ewtkbc}/{sex}/{del}")
	public List<OshiUmaJsonBean> search(@PathVariable String userId, @PathVariable String bna, @PathVariable String opt,
			@PathVariable String ewtkbc, @PathVariable String sex, @PathVariable String del) {
		try {
			String decodeParam = URLDecoder.decode(bna, "UTF-8");
			return oshiUmaService.search(decodeParam, opt, ewtkbc, sex, del, userId);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
			return null;
		}
	}

	@GetMapping("/searchU/{userId}/{bna}/{opt}/{ewtkbc}/{sex}/{del}")
	public List<OshiUmaJsonBean> getSearch(@PathVariable String userId, @PathVariable String bna,
			@PathVariable String opt, @PathVariable String ewtkbc, @PathVariable String sex, @PathVariable String del) {
		return this.search(userId, bna, opt, ewtkbc, sex, del);
	}

	@PostMapping("/listU/{userId}")
	public List<OshiUmaJsonBean> list(@PathVariable String userId) {
		return oshiUmaService.getList(userId);
	}

	@GetMapping("/listU/{userId}")
	public List<OshiUmaJsonBean> getList(@PathVariable String userId) {
		return this.list(userId);
	}

	@PostMapping("/ranklistU")
	public List<OshiUmaRankingJsonBean> ranklist() {
		return oshiUmaService.getRankingList();
	}

	@GetMapping("/ranklistU")
	public List<OshiUmaRankingJsonBean> getRanklist() {
		return this.ranklist();
	}

	@PostMapping("/ranklistWeeklyU")
	public List<OshiUmaRankingJsonBean> ranklistWeekly() {
		return oshiUmaService.getWeeklyRankingList();
	}

	@GetMapping("/ranklistWeeklyU")
	public List<OshiUmaRankingJsonBean> getRanklistWeekly() {
		return this.ranklistWeekly();
	}

	@PostMapping("/registU/{userId}/{blr}")
	public List<OshiUmaJsonBean> regist(@PathVariable String userId, @PathVariable String blr) {
		oshiUmaService.regist(userId, blr);
		return this.list(userId);
	}

	@GetMapping("/registU/{userId}/{blr}")
	public List<OshiUmaJsonBean> getRegist(@PathVariable String userId, @PathVariable String blr) {
		return this.regist(userId, blr);
	}

	@PostMapping("/deleteU/{userId}/{blr}")
	public List<OshiUmaJsonBean> delete(@PathVariable String userId, @PathVariable String blr) {
		oshiUmaService.delete(userId, blr);
		return this.list(userId);
	}

	@GetMapping("/deleteU/{userId}/{blr}")
	public List<OshiUmaJsonBean> getDelete(@PathVariable String userId, @PathVariable String blr) {
		return this.delete(userId, blr);
	}

	@PostMapping("/deleteMultiU/{userId}/{blr}")
	public List<OshiUmaJsonBean> deleteMulti(@PathVariable String userId, @PathVariable String blr) {
		String[] blrArray = blr.split("_");
		Arrays.stream(blrArray).forEach(e -> {
			oshiUmaService.delete(userId, e);
		});
		return this.list(userId);
	}

	@GetMapping("/deleteMultiU/{userId}/{blr}")
	public List<OshiUmaJsonBean> getDeleteMulti(@PathVariable String userId, @PathVariable String blr) {
		return this.deleteMulti(userId, blr);
	}
}
