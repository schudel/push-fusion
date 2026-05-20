package com.pushfusion.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.pushfusion.core.domain.app.App;
import com.pushfusion.core.domain.device.DeviceType;
import com.pushfusion.core.domain.notification.Notification;
import com.pushfusion.core.service.app.AppService;
import com.pushfusion.core.service.device.DeviceService;
import com.pushfusion.core.service.notification.NotificationService;

/**
 * Handles requests for the application home page.
 */
@Controller
public class NotificationsController {
	
	@Autowired
	AppService appService;
	
	@Autowired
	DeviceService deviceService;
	
	@Autowired
	NotificationService notificationService;
	
	@PreAuthorize("hasRole('READ_PUSH')")
	@RequestMapping(value = "/pushes", method=RequestMethod.GET)
    public String getPushes(Model model) {
		model.addAttribute("notifications", notificationService.findByEnabledState(true));
    	return "pushes";
    }
	
	@PreAuthorize("hasRole('SEND_PUSH')")
    @RequestMapping(value = "/send", method=RequestMethod.GET)
    public String sendPushNotification(
    		@RequestParam(value="appuuid", required=false) String appuuid, 
    		@RequestParam(value="iosenabled", required=false) String iosenabled, 
    		@RequestParam(value="androidenabled", required=false) String androidenabled, 
    		@RequestParam(value="windowsphoneenabled", required=false) String windowsphoneenabled, 
    		@RequestParam(value="sandbox", required=false) String sandbox,
    		@RequestParam(value="title", required=false) String title,
    		@RequestParam(value="message", required=false) String message,
    		Model model) {
    	Notification notification = new Notification();
    	if(appuuid != null){
    		App app = appService.findOne(appuuid);
    		notification.setApp(app);
    	}
    	if(iosenabled != null){
    		notification.setIosDevicesEnabled(Boolean.parseBoolean(iosenabled));
    	} else{
    		notification.setIosDevicesEnabled(true);
    	}
    	if(androidenabled != null){
    		notification.setAndroidDevicesEnabled(Boolean.parseBoolean(androidenabled));
    	} else{
    		notification.setAndroidDevicesEnabled(true);
    	}
    	if(windowsphoneenabled != null){
    		notification.setWindowsPhoneDevicesEnabled(Boolean.parseBoolean(windowsphoneenabled));
    	} else{
    		notification.setWindowsPhoneDevicesEnabled(true);
    	}
    	if(sandbox != null){
    		notification.setSandbox(Boolean.parseBoolean(sandbox));
    	} else{
    		notification.setSandbox(true);
    	}
    	if(title != null){
    		notification.setTitle(title);
    	}
    	if(message != null){
    		notification.setMessage(message);
    	}
    	model.addAttribute("notification", notification);  	
    	model.addAttribute("apps", appService.findByEnabledState(true));  
    	return "send";
    }
    
	@PreAuthorize("hasRole('SEND_PUSH')")
    @RequestMapping(value="/sendpush", method=RequestMethod.POST)
    public String send(@ModelAttribute("notification") @Validated Notification notification, BindingResult result) {
		notification.setEnabled(true);
    	if(notification.isIosDevicesEnabled()){
    		notification.getDevices().addAll((deviceService.findByDeviceType(DeviceType.IOS_DEVICE)));
    	}
    	if(notification.isAndroidDevicesEnabled()){
    		notification.getDevices().addAll(deviceService.findByDeviceType(DeviceType.ANDROID_DEVICE));
    	}
    	if(notification.isWindowsPhoneDevicesEnabled()){
    		notification.getDevices().addAll(deviceService.findByDeviceType(DeviceType.WINDOWS_DEVICE));
    	}
    	// Check if sandbox
    	if(notification.isSandbox()){
    		notification.send(true);
    	}
    	else {
    		notification.send(false);
    	}
    	notificationService.save(notification);
    	return "redirect:/send";
    }
}
