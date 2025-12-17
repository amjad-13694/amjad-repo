package com.example.demo.service;

import java.util.Optional;
import java.util.UUID;

import org.apache.coyote.http11.filters.VoidInputFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.demo.Controller.AuthController;
import com.example.demo.EmailService.EmailService;
import com.example.demo.Entity.User;
import com.example.demo.Pojo.ForgotPasswordApiData;
import com.example.demo.Pojo.LoginApiData;
import com.example.demo.Pojo.ResetPasswordApiData;
import com.example.demo.Pojo.SignUpApiData;
import com.example.demo.Repository.UserRepository;

@Service
public class AuthService {

    

	@Autowired
	public UserRepository userRepository;
	
	@Autowired
	public EmailService emailService;
	
	public PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    
	
	public User handleCreateAccount(SignUpApiData signUpApiData) throws Exception 
	{
		
		Optional<User> dbresp=userRepository.findByEmail(signUpApiData.getEmail());
		
		if(dbresp.isEmpty()) {
			User user = new User();
			
			user.setName(signUpApiData.getName());
			user.setEmail(signUpApiData.getEmail());
			user.setPassword(passwordEncoder.encode(signUpApiData.getPassword()));
			user.setMobile(signUpApiData.getMobile());
			
			User user2 = userRepository.save(user);
			
			return   user2;
		}else{
			throw new Exception("You are already an user.Please, try to Login");
		}
	}
	
	
	
	public User handleLoginApi(LoginApiData loginApiData) throws Exception
	{
		Optional<User> dbRes=userRepository.findByEmail(loginApiData.getEmail());
		
		if(dbRes.isEmpty()) {
			throw new Exception("There is no user with such email.Please, SignUp");
		}
		else {
			User user = dbRes.get();
			
			boolean	isMatches = passwordEncoder.matches(loginApiData.getPassword(),user.getPassword());
			
			if(isMatches==true) 
			{
				return  user;	
			}
			else 
			{
				throw new Exception("Password is not matching.Please,try again with valid password");
			}
			
			
		}
		
	}
	
	
	
	public void handleForgotPasswordReset(ForgotPasswordApiData forgotPasswordApiData) throws Exception {
		
	Optional<User> dbData= userRepository.findByEmail(forgotPasswordApiData.getEmail());
	
	if(dbData.isEmpty()) {
		throw new Exception("There is no user with such email.please try agin");
	}
	else {
		User userData = dbData.get();
		String passwordResetKey = UUID.randomUUID().toString();
		
		userData.setPasswordResetKey(passwordResetKey);
		userRepository.save(userData);
		
		String mailBody ="Hi "+userData.getName()+", <br/>"+
							"This is an Automated Email Sent from Springboot Application Using SMTP protocol of AWS.To reset the password use the below link:<br/>"+
							"<a href='http://localhost:8080/password-reset-Id?linkId= "+userData.getPasswordResetKey()+"'> Click Here</a><br/>"+"<b>Thanks&Regards,</b><br/>"
							+"Amjad Hussain";
		
		emailService.sendHtmlMail("shaikamzadhussain4@gmail.com",userData.getEmail(),"password Reset Link",mailBody);
		
	
	}
	}
	
	public void handleResetPasswordApi(ResetPasswordApiData resetPasswordApiData) throws Exception {
		
		if(resetPasswordApiData.getPassword().equals(resetPasswordApiData.getConfirmPassword())==false) {
			throw new Exception("Please check your passwords and then try again.Both passwords should match.");
		}
		
		Optional<User>dbResp=userRepository.findByPasswordResetKey(resetPasswordApiData.getPasswordResetKey());
		
		if(dbResp.isEmpty()) {
			throw new Exception("Invalid Password Reset key or Expired");
		}
		else {
			User userData = dbResp.get();
			
			userData.setPassword(passwordEncoder.encode(resetPasswordApiData.getPassword()));
			
			userData.setPasswordResetKey("");
			
			userRepository.save(userData);
		}
		
	}
	
	
}
