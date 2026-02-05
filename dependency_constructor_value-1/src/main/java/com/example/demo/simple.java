package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/spring")
public class simple {
	@GetMapping("/get")
	@ResponseBody
	public String ad() {
		return "The program is displayed on server not java program";
	}
	

}
