package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GetAPIs {
	/*
	 * https://www.youtube.com/watch?v=16L-74tvVOI
	 * Server name/ domain name: https://www.youtube.com
	 * path : /watch (?)queryparameters
	 * data: v=16L-74tvVOI
	 *       [v: key] 
	 *       
	 *       //	https://www.amazon.in/s?k=iphone+15+128%2Bgb&crid=Z5BET2HGWNGS
	 */
	 
	@GetMapping("watch")
	public String getVideoDetails(@RequestParam String v) 
	{
		return "Video Id is: " +  v;
	}
	@GetMapping("s")
	public String getProductDetails(@RequestParam String k,@RequestParam String crid){
		return "ProductId is: " + k + " Crid Id is: "+ crid; 
	}
	@GetMapping("n")
	public String getName(@RequestParam String name) 
	{
		return "name is: "+name;
	}

}
