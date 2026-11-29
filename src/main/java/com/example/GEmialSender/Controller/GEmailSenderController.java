package com.example.GEmialSender.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;


import com.example.GEmialSender.Model.GEmailSender;
import com.example.GEmialSender.Service.GEmailSenderService;

@Controller

public class GEmailSenderController {
	
	@Autowired
	GEmailSenderService gEmailSenderService;
	
    // @ModelAttribute takes the data submitted from the HTML form and puts it into a GEmailSender Java object
	// @ResponseBody = Return the actual data/content to the client, instead of returning a view name.
	
	@PostMapping("/sendmail")
	@ResponseBody
	public String sendMail(@ModelAttribute GEmailSender gEmailSender) {
		gEmailSenderService.sendMail(gEmailSender);
		return "sent";
	}
}
