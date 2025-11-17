package com.example.demo;

import javax.xml.stream.events.Comment;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.pojo.Comments;

@RestController
public class PostApis {
	
	@GetMapping("auth-login")
	public String gtlogin() {
		return "login Successfull from get Api";
	}
	
	@PostMapping("auth-login")
	public String login(@RequestParam String email, @RequestParam String password) 
	{
		return "login Successfull: " + "Email: "+  email + " , Password: "+ password;
	}
	@PostMapping("auth/signUp")
	public String signUp(@RequestBody UserData userData)
	{
		
		return "SignUp Successfull: "+ userData.toString();
	}
	@PostMapping("auth/signUp/v2")
	public String signUpv2(@ModelAttribute UserData signUp) {
		return "SignUp Successfull: " + signUp.toString();
	}
	@PostMapping("auth-resetPassword")
	public String reset(@RequestParam String email)
	{
		return "mail sent.please check your inbox." + "Email: "+ email;
	}
	
	@PostMapping("v1/login")
	public String login(@RequestBody LoginData loginData) {
		
		String dbEmail = "shaikamzadhussain4@gmail.com";
		String dbPassword = "amjad1234";
		if(dbEmail.equals(loginData.getEmail()) && dbPassword.equals(loginData.password)) {
			return "Login Success";
		}
		else {
			return "Invalid Credentials";
		}
		
	}
	/*
	 * new row add - then post
	 */
	
	@PostMapping("/comments/add")
	public String addComments(@RequestBody Comments apiData) 
	{
		return "Comments Added: " + apiData.toString();
	}
	
	/*
	 * existing data:
	 * edit,update only one or few columns in a row data then patch.
	 */
	@PatchMapping("/comments/{commentId}")
	public String updateComment(@PathVariable String commentId) {
		return "updated the comment for commentId: "+ commentId;
	
	}
	/*
	 * put - update as whole in a row.complete all the columns are update with the new data.
	 */
	
	@PutMapping("comments/{commentId}")
	public String updateComplete(@PathVariable String commentId,@RequestBody Comments apiData) 
	{
		return "comment updated: " + commentId +  apiData.toString() ;
		
	}
	/*
	 * delete data based on Id ect...
	 */
	
	@DeleteMapping("/comments/{commentId}")
	public String deleteComment(@PathVariable String commentId) {
		return "comment deleted with commentId: " + commentId;
	}
	
	
}
