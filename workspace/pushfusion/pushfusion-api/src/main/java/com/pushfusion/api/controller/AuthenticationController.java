package com.pushfusion.api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthenticationController {
	
	@RequestMapping("/authenticate")
	public String authenticate(@RequestParam(value="username") String name, @RequestParam("password") String password){
		return name + " " + password;
	}
}
