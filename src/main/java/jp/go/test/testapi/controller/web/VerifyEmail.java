package jp.go.test.testapi.controller.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jp.go.test.testapi.exception.MessageCheck;
import jp.go.test.testapi.service.OICService;

@Controller
public class VerifyEmail {

	@Autowired
	OICService authenticationService;

	@GetMapping("/verifyemail")
	public String verifyEmail(Model model, @RequestParam("token") String emailToken) {
		model.addAttribute("result", authenticationService.meEmailVerified(emailToken));
		return "verify_email_page";
	}	
}
