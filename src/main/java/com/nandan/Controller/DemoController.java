package com.nandan.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class DemoController {
	

	@GetMapping("/greet")
	public String msg(Model model) {
		
		int i=10/0;
		String msgString = "Good Morning..!!!";
		model.addAttribute("msg", msgString);

		return "index";
	}
	
	@GetMapping("/wish")
	public String getmsg(Model model) {
		String msgString = "Hello Bro..!!!";
		String string = null;
		string.length();
		model.addAttribute("msg", msgString);
		return "index";
	}
	
	
}
