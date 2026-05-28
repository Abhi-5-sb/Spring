package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Testcontroller {
	@RequestMapping("/info")
	public String msg(Model model) {
		model.addAttribute("name","Rekha");
		model.addAttribute("age","25");
		return "display.jsp";
	}
	

}
