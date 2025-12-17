package com.example.demo.Pojo;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ForgotPasswordApiData {

	@NotNull(message="email is missing")
	@Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-z0-9._]+\\.[a-zA-Z]{2,}$",message = "Please, Enter your email in a proper format.")
	private String email;
}
