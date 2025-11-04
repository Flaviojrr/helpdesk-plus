package com.helpdeskplus.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("hello")
public class helpDeskController {
	
	@GetMapping
	public String hello() {
		System.out.println("hello World");
		return "hello World";
	}
}
