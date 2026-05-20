package com.pushfusion.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.pushfusion.core.domain.device.DeviceType;
import com.pushfusion.core.service.app.AppService;
import com.pushfusion.core.service.device.DeviceService;
import com.pushfusion.core.service.notification.NotificationService;
import com.pushfusion.core.service.user.PermissionService;
import com.pushfusion.core.service.user.RoleService;
import com.pushfusion.core.service.user.UserService;
import com.pushfusion.api.model.DashboardModel;

@RestController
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

	@RequestMapping(value="/dashboard", method=RequestMethod.GET)
	public ResponseEntity<DashboardModel> getDashboardInformation(){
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
    	return new ResponseEntity<DashboardModel> (dashboardModel, HttpStatus.OK);
	}
	
	@RequestMapping(value="/dashboard2", method=RequestMethod.GET)
	public DashboardModel getDashboardInformation2(){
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
    	return dashboardModel;
	}
}
