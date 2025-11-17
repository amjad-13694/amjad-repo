package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/*
 * https://www.instagram.com/p/DQMu-RMgZh1gXsw0b2xKh188eLd6v1QVbelVig0/
 */
@RestController
public class GetAPI2 {
	
	@GetMapping("p/{pre}")
	public String getDetails(@PathVariable String pre) {
		return "path is: "+ pre; 
	}
	

}
