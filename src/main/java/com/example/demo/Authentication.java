package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Authentication {
	@GetMapping("login-auth")
	public String login() {
		System.out.println("login API");
		return "Login Successfull";
	}
	@GetMapping("create-account")
	public String signUp() {
		System.out.println("Sign Up API");
		return "Account Created and SignUp Success";
	}
	@GetMapping("reset-auth")
	public String resetPassword() {
		System.out.println("password reset");
		return "Password reset Successfull";
	}
}
