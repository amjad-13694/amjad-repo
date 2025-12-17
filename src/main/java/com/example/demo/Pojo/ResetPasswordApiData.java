package com.example.demo.Pojo;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ResetPasswordApiData {

	@NotNull(message = "password is missing")
	@Size(min = 8,message = "Password should contain minimum 8 characters")
	private String password;
	
	private String passwordResetKey;
	
	@NotNull(message = "password is missing")
	@Size(min = 8,message = "Password should contain minimum 8 characters")
	private String confirmPassword;
	
	
}
