package com.example.demo.service;

import java.security.Identity;
import java.security.PublicKey;

import org.springframework.beans.factory.config.DeprecatedBeanWarner;
import org.springframework.stereotype.Service;

import com.example.demo.pojo.LoginApiData;
import com.example.demo.pojo.SignUpApi;

@Service
public class AuthService {

//	public String login(LoginApiData loginApiData){
//	{
//		String dbEmailString = "shaikamzadhussain4@gmail.com";
//		String dbPasswordString = "1234567890";
//		
//		/*
//		 * regex expression
//		 * "^[a-zA-Z0-9._%+-]"+"@[a-zA-z0-9._]"+"\\.[a-zA-Z]{2,}$"
//		 */
//		
////		System.out.println(loginApiData.getEmail().matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9._]+\\.[a-zA-Z]{2,}$"));
//		
//		
//		boolean isEmailvalid = loginApiData.getEmail().matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9._]+\\.[a-zA-Z]{2,}$");
//		boolean isPasswordValid = loginApiData.getPassword().matches("\\d{10}");
////		
////		
//		if(!isEmailvalid) {
//			return "email is not in proper format";
//		}
//		
//		if(!isPasswordValid) {
//			return "password is not in proper format";
//		}
//		
////		if(loginApiData.getEmail()==null) {
////			return "email is missing";
////		}
////		else {
////			if(loginApiData.getEmail().length()==0) {
////				return "email should not be empty";
////			}
////		}
////		
////		
////		
////		if(loginApiData.getPassword()==null) {
////			return "password is mandatory";
////		}
////		else {
////			if(loginApiData.getPassword().length()==0) {
////				return "password is empty";
////			}
////		}
//		
//		if(dbEmailString.equals(loginApiData.getEmail()) && dbPasswordString.equals(loginApiData.getPassword())) {
//			return "login Success";
//		}
//		else {
//			return "Invalid Credentials";
//		}
//		
//	}
	
//	"^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9._]+\\.[a-zA-Z]{2,}$"
		
//	}
	
	public String signUp(SignUpApi signUpApi) 
	{
		String dbUsername1 = "Amjad Hussain";
		String dbUserEmail1 = "Shaikamzadhussain4@gmail.com";
		String dbUserPassword1 = "1234@password";
		String dbUserMobile = "7993033139";

		boolean isName = signUpApi.getName().matches("^[a-zA-Z ]+$");
		boolean isEmail = signUpApi.getEmail().matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9._]+\\.[a-zA-Z]{2,}$");
		boolean isMobile = signUpApi.getMobile().matches("\\d{10}");
		boolean isPassword = signUpApi.getPassword().matches("^[a-zA-Z0-9._%+-]{6,}$");
		
		if(!isName) {
			return "name is not in proper format please check";
		}
		

		if(!isEmail) {
			return "email is not in proper format please check";
		}
		

		if(!isMobile) {
			return "mobile no is not in proper format please check";
		}
		

		if(!isPassword) {
			return "password is not in proper format please check";
		}
		

		
		
		if(dbUserEmail1.equals(signUpApi.getEmail()) && dbUsername1.equals(signUpApi.getName()) &&
				dbUserMobile.equals(signUpApi.getMobile()) && dbUserPassword1.equals(signUpApi.getPassword())) 
		{
			return "user already exists";
		}
		else {
			return "sign up Success";
		}
		
		
	}
	
	public String loginOne(LoginApiData loginApiData)
	{
		
		String dbEmail = "shaikamzadhussain4@gmail.com";
		String dbPassword = "1234567890";
		
		if(dbEmail.equals(loginApiData.getEmail()) && dbPassword.equals(loginApiData.getPassword())) 
		{
			return "Login Success!!...";
		}
		else 
		{
			return "Login Failed,please check your email and password";
		}
		
	}
	
	public String loginTwo(LoginApiData loginApiDataTwo) 
	{
		String dbEmail = "shaikamzadhussain4@gmail.com";
		String dbPassword = "amjad@1234";
		
		if(dbEmail.equals(loginApiDataTwo.getEmail())&& dbPassword.equals(loginApiDataTwo.getPassword())) {
			return "Login Success..!";
		}
		else {
			return "Login Failed,Please check your email and password...!";
		}
	}
	
}


