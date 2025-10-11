/*     Summary of file  to comment on:
 *     Modified date:  7/3/2024
 *     Corresponding : revert encrypt
 *     Description of change:
 *      - block code encrypt
 */
package jp.go.test.testapi.controller;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import jp.go.test.testapi.bean.DeleteJsonBean;
import jp.go.test.testapi.bean.MemorialListJsonBean;
import jp.go.test.testapi.bean.PreviewJsonBean;
import jp.go.test.testapi.service.MemorialService;

@RestController
public class MemorialController {
	Logger logger = LoggerFactory.getLogger(MemorialController.class);
	
	@Autowired
	MemorialService memorialService;
	
	@PostMapping("/list/{userId}")
	public List<MemorialListJsonBean> list(@PathVariable String userId) {
		return memorialService.getList(userId);
	}
	@GetMapping("/list/{userId}")
	public List<MemorialListJsonBean> getList(@PathVariable String userId) throws UnsupportedEncodingException {
        return memorialService.getList(userId);
	}

	@PostMapping("/regist/{userId}/{qrCode}")
	public PreviewJsonBean regist(@PathVariable String userId, @PathVariable String qrCode) throws UnsupportedEncodingException {
        return memorialService.regist(userId,qrCode);
	}

	@GetMapping("/regist/{userId}/{qrCode}")
	public PreviewJsonBean getRegist(@PathVariable String userId, @PathVariable String qrCode) throws UnsupportedEncodingException {
        return memorialService.regist(userId,qrCode);
	}

	@PostMapping("/delete/{userId}/{memorialId}")
	public DeleteJsonBean delete(@PathVariable String userId, @PathVariable String memorialId) throws UnsupportedEncodingException {
        return memorialService.delete(userId,memorialId);
	}

	@GetMapping("/delete/{userId}/{memorialId}")
	public DeleteJsonBean getDelete(@PathVariable String userId, @PathVariable String memorialId) throws UnsupportedEncodingException {
        return memorialService.delete(userId,memorialId);
	}

	@PostMapping("/multipleDelete/{userId}/{memorialIds}")
	public List<MemorialListJsonBean> multipleDelete(@PathVariable String userId, @PathVariable String memorialIds) throws UnsupportedEncodingException {
		return memorialService.deleteSelected(userId,memorialIds);
	}

	@GetMapping("/multipleDelete/{userId}/{memorialIds}")
	public List<MemorialListJsonBean> getMultipleDelete(@PathVariable String userId, @PathVariable String memorialIds) throws UnsupportedEncodingException {
		return memorialService.deleteSelected(userId,memorialIds);
	}

	@PostMapping("/view/{userId}/{memorialId}")
	public PreviewJsonBean view(@PathVariable String userId, @PathVariable String memorialId) throws UnsupportedEncodingException {
        return memorialService.view(userId,memorialId);
	}

	@GetMapping("/view/{userId}/{memorialId}")
	public PreviewJsonBean getView(@PathVariable String userId, @PathVariable String memorialId) throws UnsupportedEncodingException {
        return memorialService.view(userId,memorialId);
	}


}
