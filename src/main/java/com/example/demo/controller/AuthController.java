package com.example.demo.controller;

import java.lang.invoke.StringConcatFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Flow.Publisher;

import org.hibernate.validator.internal.metadata.facets.Validatable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.*;
import com.example.demo.pojo.LoginApiData;
import com.example.demo.pojo.SignUpApi;
import com.example.demo.service.AuthService;
import com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer;

import ch.qos.logback.core.joran.conditional.ElseAction;
import jakarta.validation.Valid;

@RestController
public class AuthController {

    private final GetAPIs getAPIs;

    private final SswebApplication sswebApplication;

    private final GetAPI2 getAPI2;

    private final Authentication authentication;

    private final PostApis postApis;
	
	@Autowired
	public AuthService authService;

    AuthController(PostApis postApis, Authentication authentication, GetAPI2 getAPI2, SswebApplication sswebApplication, GetAPIs getAPIs) {
        this.postApis = postApis;
        this.authentication = authentication;
        this.getAPI2 = getAPI2;
        this.sswebApplication = sswebApplication;
        this.getAPIs = getAPIs;
    }
	
//	@PostMapping("v2/login")
//	public String login(@RequestBody LoginApiData loginApiData) 
//	{
//		/*
//		AuthService authservice = new AuthService();
//		authservice.login(loginApiData);
//		also we can automate this step as well using the @Autowired
//		*/ 
//		String responseString = authService.login(loginApiData);
//		
//		return responseString;
//	}
	
	
	@PostMapping("v2/signUp")
	public String signUp(@RequestBody SignUpApi signUpApi) {
		
		String respoString2 = authService.signUp(signUpApi);
		
//		return authService.signUp(signUpApi);
		return respoString2;
		}

	
	@PostMapping("v3/login")
	public Map<String, String> loginOne(@Valid@RequestBody LoginApiData loginApiData,BindingResult validationResult)
	{
		
		System.out.println(validationResult.hasErrors());
		
		if(validationResult.hasErrors()) {
			
			Map<String, String> maperrors = new HashMap<String, String>();
			
			validationResult.getFieldErrors().forEach(error->maperrors.put(error.getField(), error.getDefaultMessage()));
			
			System.out.println(maperrors);
			maperrors.put("login result", "Failed");
		return maperrors;
			
		}
		
		else 
		{
			String responseString = authService.loginOne(loginApiData);
			Map<String,String> map = new HashMap<String, String>();
			map.put("login result ", responseString);
			map.put("result", "Success");
			return map;
		}
		
	}
	

	
	@PostMapping("v4/login")
	public ResponseEntity<Map<String, Object>> loginTwo(@Valid @RequestBody LoginApiData loginApiDataTwo,BindingResult validationResult) 
	{
		
		
		System.out.println(validationResult.hasErrors());
		
		int [] numbers = {1,2,3,4,5};		
		if(validationResult.hasErrors()) {
			Map<String, String>mapErrors = new HashMap<String, String>();
			validationResult.getFieldErrors().forEach(error->{
				mapErrors.put(error.getField(), error.getDefaultMessage());
				
			});
			
			System.out.println(mapErrors);
			Map<String, Object> errorsMap = new HashMap<String, Object>();
			errorsMap.put("Login Result", "Failed");
			errorsMap.put("errors", mapErrors);
			errorsMap.put("numbers", numbers);
			errorsMap.put("NoofAttempts", 6);
			errorsMap.put("message", "Unable to process your request");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorsMap);
			
		}
		else
		{
			String respString = authService.loginTwo(loginApiDataTwo);
			Map<String,String>UserDetails = new HashMap<String, String>();
			
			UserDetails.put("name","Amjad");
			UserDetails.put("enail", loginApiDataTwo.getEmail());
			UserDetails.put("Mobile", "7993033139");
			UserDetails.put("profile_pic","https://cloudfront.aws.com/");
			
			Map<String,Object>respMap = new HashMap<String, Object>();
			respMap.put("Login Result", respString);
			respMap.put("Result","Success");
			respMap.put("userDetails", UserDetails);
			
			
			return ResponseEntity.status(HttpStatus.OK).body(respMap);
		}
	
		
		
	}
	
	

	
}
