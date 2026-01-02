package com.jwt.userController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("welcome")
public class WelcomeController {
	
	
	@GetMapping("/{name}")
	public String message(@PathVariable String name) {
		return "Hello from spring jwt token : "+name;
	}
	
	
	
	
	
	
	

}
