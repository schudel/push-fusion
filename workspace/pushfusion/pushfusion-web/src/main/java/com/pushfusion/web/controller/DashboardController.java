package com.pushfusion.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.pushfusion.core.domain.device.DeviceType;
import com.pushfusion.core.service.app.AppService;
import com.pushfusion.core.service.device.DeviceService;
import com.pushfusion.core.service.notification.NotificationService;
import com.pushfusion.core.service.user.PermissionService;
import com.pushfusion.core.service.user.RoleService;
import com.pushfusion.core.service.user.UserService;
import com.pushfusion.web.model.DashboardModel;
/**
 * Handles requests for the application home page.
 */
@Controller
public class DashboardController {
	@Autowired
	UserService userService;
	
	@Autowired
	DeviceService deviceService;
	
	@Autowired
	AppService appService;
	
	@Autowired
	NotificationService notificationService;
	
	@Autowired
	RoleService roleService;
	
	@Autowired
	PermissionService permissionService;
   
	@PreAuthorize("hasRole('READ_DASHBOARD')")
    @RequestMapping(value = "/", method=RequestMethod.GET)
    public String home(Model model) {
    	//userService.initializeAdministrator();
    	DashboardModel dashboardModel = new DashboardModel();
    	dashboardModel.setNumberOfAndroidDevices(deviceService.countByDeviceTypeAndEnabled(DeviceType.ANDROID_DEVICE));
    	dashboardModel.setNumberOfIosDevices(deviceService.countByDeviceTypeAndEnabled(DeviceType.IOS_DEVICE));
    	dashboardModel.setNumberOfWindowsPhoneDevices(deviceService.countByDeviceTypeAndEnabled(DeviceType.WINDOWS_DEVICE));
    	dashboardModel.setNumberOfApps(appService.countEnabled());
    	dashboardModel.setNumberOfSentNotifications(notificationService.countEnabled());
    	dashboardModel.setNumberOfUsers(userService.count());
    	dashboardModel.setNumberOfRoles(roleService.count());
    	dashboardModel.setNumberOfPermissions(permissionService.count());
    	dashboardModel.setNumberOfSentiOSNotifications(notificationService.countEnabledStateAndiOSPlattform(true));
    	dashboardModel.setNumberOfSentAndroidNotifications(notificationService.countEnabledStateAndAndroidPlattform(true));
    	dashboardModel.setNumberOfSentWindowsPhoneNotifications(notificationService.countEnabledStateAndWindowsPhonePlattform(true));
    	dashboardModel.setApps(appService.findByEnabledState(true));
    	model.addAttribute("dashboardModel", dashboardModel);
    	return "dashboard";
    }
}
