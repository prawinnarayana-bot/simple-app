package com.example.simpleapp;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

	@GetMapping("/hello") // Change this from "/" to "/hello"
	public String home() {
	    return "index";
	}
}