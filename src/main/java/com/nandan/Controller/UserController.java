package com.nandan.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

	@GetMapping("/user")
	public String msg(Model model) {
		int i = 10 / 0;
		String msgString = "Good Afternoon..!!!";
		model.addAttribute("msg", msgString);

		return "index";
	}
}
