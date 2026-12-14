package com.bhn.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeOperationsController {
	
	@GetMapping("/")
	public String showHomePage() {
//		redirect the request
		return "redirect:hospital/";
		
	}

}
