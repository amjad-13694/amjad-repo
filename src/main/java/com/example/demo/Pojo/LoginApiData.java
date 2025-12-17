package com.example.demo.Pojo;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginApiData {

	@NotNull(message = "email is missing")
	@Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-z0-9._]+\\.[a-zA-Z]{2,}$",message = "Please, Enter your email in a proper format.")
	private String email;
	
	@NotNull(message = "password is missing")
	@Size(min = 8,message = "Password should contain minimum 8 characters")
	private String password;
	
	
}
