package com.example.demo.Pojo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignUpApiData {
/*
 :"^\\+91\\s[6-9]\\d{9}$",message = "Please, Enter your mobile number in proper format
 */
	@NotNull(message = "name is missing")
	@NotBlank(message="name field should not be blank")
	@Size(min = 5,message = "size should be min 5 characters")
	private String name;
	
	@NotNull(message = "email is missing")
	@Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-z0-9._]+\\.[a-zA-Z]{2,}$",message = "Please, Enter your email in a proper format.")
	private String email;
	
	@NotNull(message = "password is missing")
	@Size(min = 8,message = "Password should contain minimum 8 characters")
	private String password;
	
	@NotNull(message = "mobile number is missing")
	@Pattern(regexp ="^\\+91\\s*[6-9]\\d{9}$",message = "Please,Enter your mobile number in a proper format")
	private String mobile;
}
