package com.pushfusion.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
/**
 * Handles requests for the application home page.
 */
@Controller
public class LoginController {
	@Autowired
	MessageSource message;
   
    @RequestMapping(value = "/login", method=RequestMethod.GET)
    public String login() {
    	return "login";
    }
    
    @RequestMapping(value = "/loginError", method=RequestMethod.GET)
    public String loginError(Model model) {
    	model.addAttribute("isError", true);
    	model.addAttribute("errorMessage",message.getMessage("login.errormessage", null, LocaleContextHolder.getLocale()));
    	return "login";
    }
}
