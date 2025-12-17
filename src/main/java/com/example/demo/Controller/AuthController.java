package com.example.demo.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.EmailService.EmailService;
import com.example.demo.Entity.User;
import com.example.demo.Pojo.ForgotPasswordApiData;
import com.example.demo.Pojo.LoginApiData;
import com.example.demo.Pojo.ResetPasswordApiData;
import com.example.demo.Pojo.SignUpApiData;
import com.example.demo.service.AuthService;

import jakarta.mail.MessagingException;
import jakarta.validation.Valid;

@RestController
public class AuthController {

	@Autowired
	public AuthService authService;
	
	
	@Autowired
	public EmailService emailService;
	
		/*
		 * comment text, user_id, video_id, datetime
		 * regex expression
		 * "^[a-zA-Z0-9._%+-]"+"@[a-zA-z0-9._]"+"\\.[a-zA-Z]{2,}$"
		 * \\d{10}
		 */
	
	@PostMapping("/create-account-signUp")
	public ResponseEntity<Map<String, Object>> createAccount(@Valid @RequestBody SignUpApiData signUpApiData) throws Exception
	{
		User userObj=authService.handleCreateAccount(signUpApiData);
		
		Map<String, Object> respObj = new HashMap<String, Object>();
		
		respObj.put("status", "Successfull");
		respObj.put("Data", userObj);
		
		
 		
		return ResponseEntity.status(HttpStatus.OK).body(respObj);
	}
	
	
	
	
	
	
	/*
	 Login Api
	 1.Api path
	 2.recieve data -> email,password
	 3.database Query
	 4.record exists -> login Success else invalid Login Credentials.
	 */
	
	@PostMapping("/login")
	public ResponseEntity<Map<String, Object>> createLogin(@RequestBody LoginApiData loginApiData) throws Exception
	{
		User user = authService.handleLoginApi(loginApiData);
		
		Map<String, Object> resposnseMap = new HashMap<String, Object>();
		resposnseMap.put("Status", "Successfull");
		resposnseMap.put("Data", user);
		return ResponseEntity.status(HttpStatus.OK).body(resposnseMap);
	}
	
	@GetMapping("Send-Simple-Email")
	public ResponseEntity<?> sendSimpleMail(){
		String fromEmail ="shaikamzadhussain4@gmail.com";
		String toEmail ="amzadsha94@gmail.com";
		String subject = "test-simple-mail";
		String mailBody = "Hi,\n"+"\n"+"This is automatic mail sent from the springboot application using smtp.\n"+"\nThanks&Regards,\n"+"Amjad\n";
		
		
		emailService.sendSimpleMail(fromEmail, toEmail, subject, mailBody);
		
		Map<String, String> respMap = new HashMap<String, String>();
		respMap.put("Status", "Success");
		respMap.put("message", "Email Sent Successfully");
		
		return ResponseEntity.status(HttpStatus.OK).body(respMap);
	}
	
	
	@GetMapping("Send-Email-Using-Mime")
	public ResponseEntity<?>handleMimeMails() throws MessagingException{
		
		String fromEmail = "shaikamzadhussain4@gmail.com";
		String toEmail = "amzadsha94@gmail.com";
		String subject = "text-mime-message";
		String mailBody ="Hi Amjad,<br/>"+"This is an automated Email sent from Springboot application using SMTP.to reset your password please click on the below link:<br/>"
							+"<a href=\"https://www.softwareschool.co\">Click here</a><br/>"+"<b>Thanks & Regards,</b><br/>"+"Amjad Husssain<br/>";
		emailService.sendHtmlMail(fromEmail, toEmail, subject, mailBody);
		Map<String, String>respMap = new HashMap<String, String>();
		
		respMap.put("result","Success");
		respMap.put("message", "Email sent using html");
		
		
		return ResponseEntity.status(HttpStatus.OK).body(respMap);
		
	}
	
	@GetMapping("/send-Html-Template-Mime")
	public ResponseEntity<?>handleHtmlResponseEntity() throws MessagingException{
		String fromEmail = "shaikamzadhussain4@gmail.com";
		String toEmail = "amzadsha94@gmail.com";
		String subject = "text-mime-message";
		String fileName ="test_html";
		
		emailService.sendHtmlTemplateEmail(fromEmail, toEmail, subject, fileName);
		
		Map<String, String>resMap = new HashMap<String, String>();
		resMap.put("result", "Success");
		resMap.put("message","Html Template Email Sent");
		
		
		return ResponseEntity.status(HttpStatus.OK).body(resMap);
		
	}
	
	@PostMapping("/forgot-email")
	public ResponseEntity<?>forgotPassword(@Valid @RequestBody ForgotPasswordApiData forgotPasswordApiData) throws Exception
	{
		authService.handleForgotPasswordReset(forgotPasswordApiData);
		
		
		Map<String, String>respMap=new HashMap<String, String>();
		respMap.put("result", "success");
		respMap.put("message", "Password Reset Link has been sent to the Email");
		
		return ResponseEntity.status(HttpStatus.OK).body(respMap);
	}
	
	
	@PostMapping("/reset-password-uri")
	public ResponseEntity<?>handleResetPasswordApi(@Valid @RequestBody ResetPasswordApiData resetPasswordApiData) throws Exception{
		
		authService.handleResetPasswordApi(resetPasswordApiData);
		
		Map<String,String>map=new HashMap<String, String>();
		map.put("result", "success");
		map.put("message", "password reset has been Successfull");
		
		return ResponseEntity.status(HttpStatus.OK).body(map);
		
		
		
	}
	
}

