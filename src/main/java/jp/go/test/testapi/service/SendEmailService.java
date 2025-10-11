/*     Summary of file  to comment on:
 *     Modified date:  23/12/2023
 *     Corresponding : slide #3
 *     Description of change:
 *      - config send email to user
 *      - config url fro env production
 */
package jp.go.test.testapi.service;



import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import javax.mail.internet.MimeMessage;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;


@Service
public class SendEmailService {

    private final JavaMailSender sender;

    public SendEmailService(JavaMailSender sender) {
        this.sender = sender;
    }

    @Value("${env.email-to}")
    private String emailTo;

    @Value("${env.email-from}")
    private String emailFrom;
    
    @Value("${env.host-content}")
    private String hostContent;
    
    public Map<String, Object> sendEmailFormat(String emailUser, String token, String expiryTime) {
    	Map<String, Object> rs = new HashMap<>();
        try {
	    	if (StringUtils.isBlank(token)) {
	    		rs.put("success", false);
	    		rs.put("message", "Your inquiry has been <br> successfully sent!");
	            return rs;
	        }
	    	LocalDateTime expiryTimeLocal = LocalDateTime.parse(expiryTime, DateTimeFormatter.ISO_DATE_TIME);
	        LocalDateTime newExpiryTime = expiryTimeLocal.plusHours(9);
	        int year = newExpiryTime.getYear();
	        int month = newExpiryTime.getMonthValue();
	        int day = newExpiryTime.getDayOfMonth();
	        int hour = newExpiryTime.getHour();
	        int minute = newExpiryTime.getMinute();
	        int second = newExpiryTime.getSecond();
	    	String emailSubject = "Email Change Request";
	    	String url = hostContent+"/verifyemail?token="+token;
	    	
			String emailContent = "<div class=\"container\">\r\n" + 
					"   <img src=\"http://localhost:8080/images/horse_racing_logo.png\" alt=\"LOGO\" class=\"logo\"> \r\n" + 
					"   <p style=\"text-align: justify;\">Please tap on the email verification below to complete your email address change.</p>\r\n" + 
					"   <b> <a href=\""+url+"\" class=\"btn\" style=\"display: inline-block ; padding: 10px 20px ; background-color: #ffac2f ; color: #0985f7\" target=\"_other\" rel=\"nofollow\">Verify Email</a> </b> \r\n" + 
					"   <p style=\"background-color: #dfdfdf ; padding: 10px 20px; margin-top: 60px;\">Details</p>\r\n" + 
					"   <p style=\"text-align: justify;\">If the verification page link does not work, please copy the following URL and paste it into your browser address bar.</p>\r\n" + 
					"   <p><a href=\""+url+"\" target=\"_other\" rel=\"nofollow\" style=\"color: #2887F7; word-wrap: break-word;\">"+url+"</a></p>\r\n" + 
					"   <p style=\"color: red;\">Important: This link will expire on "+month+"/"+day+"/"+year+" at "+hour+":"+minute+":"+second+" JST.</p>\r\n" + 
					"   <p style=\"text-align: justify;\">If the link expires, please request a new email change verification.</p>" + 
					"   <p style=\"text-align: justify;\">This email address is for delivery only. Please do not reply to this message.</p>" + 
					"   <p style=\"margin-top: 60px;text-align: justify;\">This is a system-generated message. Please do not reply to this message.</p>\r\n" + 
					"   <div style=\"text-align: center;\"><p>Copyright © IMT Solutions All rights reserved .</p></div>\r\n" + 
					"</div>";

	    	// Send email to Horse Racing API administrators
//	        String[] configEmails = emailTo.split(",");
//	        int emailToCount = configEmails.length;
//	        for (int i = 0; i < emailToCount; i++) {
//	        	if(!StringUtils.isBlank(configEmails[i])) {
//		        	String mailTo = configEmails[i];
//			        sendEmail(mailTo, emailSubject, emailContent);
//	        	}
//	        }
	        
	        // Send email to user
	        sendEmail(emailUser, emailSubject, emailContent);
	       
	        rs.put("success", true);
    		rs.put("message", "Your inquiry has been successfully sent!");
            return rs;
        }
		catch(Exception e) {
    		System.err.println("Exception: " + e.getMessage());
            rs.put("success", false);
    		rs.put("message", e.getMessage());
            return rs;
		}
    }


    public Boolean sendEmail(String emailTo, String emailSubject, String emailContent) {
        try {
            MimeMessage message = sender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(emailFrom);
            helper.setTo(emailTo);
            helper.setSubject(emailSubject);
            helper.setText(emailContent, true); // Set HTML content to true

            this.sender.send(message);
            return true;
        } catch (Exception e) {
            System.err.println("Exception: " + e.getMessage());
            return false;
        }
    }
}
