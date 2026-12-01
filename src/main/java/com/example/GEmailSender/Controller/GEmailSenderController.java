package com.example.GEmailSender.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.GEmailSender.Model.GEmailSender;
import com.example.GEmailSender.Service.GEmailSenderService;

@Controller
public class GEmailSenderController {
	
	@Autowired
	GEmailSenderService gEmailSenderService;
	
	@GetMapping("/")
	public String emailform() {
		return "GEmailSenderForm";
	}
	
    // @ModelAttribute takes the data submitted from the HTML form and puts it into a GEmailSender Java object
	// @ResponseBody = Return the actual data/content to the client, instead of returning a view name.
	
	@PostMapping("/sendmail")
	@ResponseBody
	public String sendMail(@RequestBody GEmailSender gEmailSender) {
		gEmailSenderService.sendMail(gEmailSender);
		return "Email is sent!";
	}
}
