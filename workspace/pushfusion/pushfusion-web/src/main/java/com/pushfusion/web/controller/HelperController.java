package com.pushfusion.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import com.pushfusion.core.service.user.PermissionService;
/**
 * Handles requests for the application home page.
 */
@Controller
public class HelperController {
	@Autowired
	PermissionService permissionService;
	
	//@PreAuthorize("hasRole('READ_USERS')")
    @RequestMapping(value = "/helper/updatePermissionsInDatabase", method=RequestMethod.GET)
    public String updatePermissionsInDatabase(Model model) {
    	model.addAttribute("title", "Update Permissions In Database");
    	String message = "";
    	try {
    		permissionService.updatePermissionsInDatabase();
    		message = "Success!";
    	}
		catch(Exception e) {
			message = e.getMessage();
		}
    	model.addAttribute("message", message);
		return "helper";
    }
}
