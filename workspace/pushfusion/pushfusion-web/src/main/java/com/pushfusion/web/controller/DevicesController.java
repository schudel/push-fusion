package com.pushfusion.web.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.pushfusion.core.domain.device.AbstractDevice;
import com.pushfusion.core.domain.device.AndroidDevice;
import com.pushfusion.core.domain.device.IosDevice;
import com.pushfusion.core.domain.device.WindowsDevice;
import com.pushfusion.core.service.device.DeviceService;
/**
 * Handles requests for the application home page.
 */
@Controller
public class DevicesController {
	@Autowired
    DeviceService deviceService;
	
	@PreAuthorize("hasRole('READ_DEVICES')")
    @RequestMapping(value = "/devices", method=RequestMethod.GET)
    public String getDevices(Model model) {
    	List<AbstractDevice> devices = deviceService.findByEnabledState(true);
    	String coordinateString = "";
    	List<IosDevice> iosDevices = new ArrayList<IosDevice>();
    	List<AndroidDevice> androidDevices = new ArrayList<AndroidDevice>();
    	List<WindowsDevice> windowsPhoneDevices = new ArrayList<WindowsDevice>();
    	for(int i = 0; i < devices.size(); i++){
    		switch(devices.get(i).getDeviceType()) {
    			case IOS_DEVICE:
    				coordinateString += ((IosDevice)devices.get(i)).getName() + "," + devices.get(i).getLatitude() + "," + devices.get(i).getLongitude() + ",IOS_DEVICE" + ":";
    				iosDevices.add((IosDevice)devices.get(i));
    				break;
    			case ANDROID_DEVICE:
    				coordinateString += ((AndroidDevice)devices.get(i)).getHost() + "," + devices.get(i).getLatitude() + "," + devices.get(i).getLongitude() + ",ANDROID_DEVICE" + ":";
    				androidDevices.add((AndroidDevice)devices.get(i));
    				break;
    			case WINDOWS_DEVICE:
    				coordinateString += ((WindowsDevice)devices.get(i)).getDeviceName() + "," + devices.get(i).getLatitude() + "," + devices.get(i).getLongitude() + ",WINDOWS_DEVICE" + ":";
    				windowsPhoneDevices.add((WindowsDevice)devices.get(i));
    				break;
    		}
    	}
    	if(coordinateString.length() > 0){
        	coordinateString = coordinateString.substring(0, coordinateString.length() - 1);
        	model.addAttribute("coordinates", coordinateString);
    	}
    	model.addAttribute("iosDevices", iosDevices);
    	model.addAttribute("androidDevices", androidDevices);
    	model.addAttribute("windowsPhoneDevices", windowsPhoneDevices);
    	return "devices";
    }
}
