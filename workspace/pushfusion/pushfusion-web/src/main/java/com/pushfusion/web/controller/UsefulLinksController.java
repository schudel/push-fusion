package com.pushfusion.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
/**
 * Handles requests for the application home page.
 */
@Controller
public class UsefulLinksController {
   
    @RequestMapping(value = "/guides", method=RequestMethod.GET)
    public String getGuides(Model model) {
    	return "guides";
    }
    
    @RequestMapping(value = "/faq", method=RequestMethod.GET)
    public String getFaq(Model model) {
    	return "faq";
    }
    
    @RequestMapping(value = "/privacypolicy", method=RequestMethod.GET)
    public String getPrivacyPolicy(Model model) {
    	return "privacypolicy";
    }
    
    @RequestMapping(value = "/termsandconditions", method=RequestMethod.GET)
    public String getTermsAndConditions(Model model) {
    	return "termsandconditions";
    }
}
