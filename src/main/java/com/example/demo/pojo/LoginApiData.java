package com.example.demo.pojo;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

/*
 * @NotNull(message="password is missing")
	@NotBlank(message="password cannot be empty & blank")
	@Size(min = 8,message="password cannot be below 8 characters")
	
	@NotNull(message="email is missing")
	@NotBlank(message="email cannot be blank & empty ")
	@Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9._]+\\.[a-zA-Z]{2,}$",message = "Enter a valid email")
 */



@Data
public class LoginApiData{
	
	@NotNull(message ="email is missing")
	@NotBlank(message = "Email is blank & empty")
	@Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9._]+\\.[a-zA-Z]{2,}$",message = "Enter a valid Email")
	public String email;
	
	@NotNull(message = "password is missing")
	@NotBlank(message="Password is blank & empty")
	@Size(min=8,max = 10, message = "password must be between 8 to 10 characters")
	public String password;
}
