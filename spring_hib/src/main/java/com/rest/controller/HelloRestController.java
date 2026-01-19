package com.rest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bean.Greeting;

@RestController
@RequestMapping("/test")
public class HelloRestController {
	
	
	@GetMapping("/hello")
	public String getHello() {
		return "welcome to rest api";
	}
	
	@GetMapping("/greet")
	public Greeting getMsg() {

	    Greeting g = new Greeting();  

	    g.setId(1);                  
	    g.setMessage("Welcome to Spring REST API");  

	    return g;                  
	}
	
	@GetMapping("/name/{id}")
	public String getName(@PathVariable String id ) {

	return "welcome to Sting - "+id;
}
}