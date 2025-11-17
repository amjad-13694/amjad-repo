package com.example.demo.pojo;

import java.lang.invoke.StringConcatFactory;

import lombok.Data;

@Data
public class Comments {

	private String comment;
	private String userId;
	private String videoId;
	private String commentedOn;
	
}
