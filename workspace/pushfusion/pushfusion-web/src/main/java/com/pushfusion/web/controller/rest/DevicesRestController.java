package com.pushfusion.web.controller.rest;

import java.util.List;

import org.joda.time.DateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.pushfusion.core.domain.device.AbstractDevice;
import com.pushfusion.core.domain.device.AndroidDevice;
import com.pushfusion.core.domain.device.IosDevice;
import com.pushfusion.core.domain.device.WindowsDevice;
import com.pushfusion.core.service.app.AppService;
import com.pushfusion.core.service.device.DeviceService;
/**
 * Handles requests for the application home page.
 */
@RestController
public class DevicesRestController {
	@Autowired
	AppService appService;
	@Autowired
	DeviceService deviceService;
    
	@PreAuthorize("hasRole('REGISTER_ANDROIDDEVICE')")
    @RequestMapping(value = "/rest/device/registerandroiddevice", method = RequestMethod.POST, headers="Accept=application/json")
    public ResponseEntity<String> registerAndroidDevice(@ModelAttribute("appId") String appId, 
    		@ModelAttribute("registrationId") String registrationId, 
    		@ModelAttribute("board") String board, 
    		@ModelAttribute("bootloader") String bootloader,
    		@ModelAttribute("brand") String brand,
    		@ModelAttribute("cpuabi1") String cpuabi1,
    		@ModelAttribute("cpuabi2") String cpuabi2,
    		@ModelAttribute("industrialDesign") String industrialDesign,
    		@ModelAttribute("display") String display,
    		@ModelAttribute("fingerprint") String fingerprint,
    		@ModelAttribute("hardware") String hardware,
    		@ModelAttribute("host") String host,
    		@ModelAttribute("id") String id,
    		@ModelAttribute("manufacturer") String manufacturer,
    		@ModelAttribute("model") String model,
    		@ModelAttribute("product") String product,
    		@ModelAttribute("radioVersion") String radioVersion,
    		@ModelAttribute("serial") String serial,
    		@ModelAttribute("tags") String tags,
    		@ModelAttribute("type") String type,
    		@ModelAttribute("user") String user,
    		@ModelAttribute("osVersion") String osVersion,
    		@ModelAttribute("osApiLevel") String osApiLevel) {
    	AndroidDevice device = (AndroidDevice) deviceService.findBySerialAndApp(serial, appId);
    	if(device == null) {
    		device = new AndroidDevice();
    	}
    	device.setApp(appService.findOne(appId));
    	device.setEnabled(true);
    	device.setModified(DateTime.now());
    	device.setBoard(board);
    	device.setBootloader(bootloader);
    	device.setBrand(brand);
    	device.setCpuabi1(cpuabi1);
    	device.setCpuabi2(cpuabi2);
    	device.setDisplay(display);
    	device.setFingerprint(fingerprint);
    	device.setHardware(hardware);
    	device.setHost(host);
    	device.setId(id);
    	device.setIndustrialDesign(industrialDesign);
    	device.setManufacturer(manufacturer);
    	device.setModel(model);
    	device.setOsApiLevel(osApiLevel);
    	device.setOsVersion(osVersion);
    	device.setProduct(product);
    	device.setRadioVersion(radioVersion);
    	device.setRegistrationId(registrationId);
    	device.setSerial(serial);
    	device.setTags(tags);
    	device.setType(type);
    	device.setUser(user);
    	deviceService.saveAndFlush(device);
    	return new ResponseEntity<>(HttpStatus.OK);
    }
    
	@PreAuthorize("hasRole('REGISTER_IOSDEVICE')")
    @RequestMapping(value = "/rest/device/registeriosdevice", method = RequestMethod.POST, headers="Accept=application/json")
    public ResponseEntity<String> registerIosDevice(@ModelAttribute("appId") String appId, 
    		@ModelAttribute("deviceToken") String deviceToken,
    		@ModelAttribute("name") String name, 
    		@ModelAttribute("enabled") String enabled,
    		@ModelAttribute("model") String model,
    		@ModelAttribute("systemVersion") String systemVersion,
    		@ModelAttribute("uniqueIdentifier") String uniqueIdentifier) {
    	IosDevice device = (IosDevice) deviceService.findByUniqueIdentifierAndApp(uniqueIdentifier, appId);
    	if(device == null) {
    		device = new IosDevice();
    	}
    	device.setApp(appService.findOne(appId));
    	device.setDeviceToken(deviceToken);
    	device.setEnabled(Boolean.parseBoolean(enabled.toLowerCase()));
    	device.setModel(model);
    	device.setModified(DateTime.now());
    	device.setName(name);
    	device.setSystemVersion(systemVersion);
    	device.setUniqueIdentifier(uniqueIdentifier);
    	deviceService.saveAndFlush(device);
    	return new ResponseEntity<>(HttpStatus.OK);
    }
    
	@PreAuthorize("hasRole('REGISTER_WINDOWSPHONEDEVICE')")
    @RequestMapping(value = "/rest/device/registerwindowsphonedevice", method = RequestMethod.POST, headers="Accept=application/json")
    public ResponseEntity<String> registerWindowsPhoneDevice(@ModelAttribute("appId") String appId, 
    		@ModelAttribute("pushChannelUri") String pushChannelUri,
    		@ModelAttribute("manufacturer") String manufacturer, 
    		@ModelAttribute("deviceName") String deviceName,
    		@ModelAttribute("firmwareVersion") String firmwareVersion,
    		@ModelAttribute("hardwareVersion") String hardwareVersion,
    		@ModelAttribute("totalMemory") String totalMemory,
    		@ModelAttribute("platform") String platform,
    		@ModelAttribute("osVersion") String osVersion,
    		@ModelAttribute("originalMobileOperatorName") String originalMobileOperatorName,
    		@ModelAttribute("deviceUniqueId") String deviceUniqueId) {
    	WindowsDevice device = (WindowsDevice) deviceService.findByUniqueIdentifierAndApp(deviceUniqueId, appId);
    	if(device == null) {
    		device = new WindowsDevice();
    	}
    	device.setApp(appService.findOne(appId));
    	device.setDeviceName(deviceName);
    	device.setEnabled(true);
    	device.setFirmwareVersion(firmwareVersion);
    	device.setHardwareVersion(hardwareVersion);
    	device.setManufacturer(manufacturer);
    	device.setModified(DateTime.now());
    	device.setOriginalMobileOperatorName(originalMobileOperatorName);
    	device.setOsVersion(osVersion);
    	device.setPlatform(platform);
    	device.setPushChannelUri(pushChannelUri);
    	device.setTotalMemory(totalMemory);
    	device.setUniqueIdentifier(deviceUniqueId);
    	deviceService.saveAndFlush(device);
    	return new ResponseEntity<>(HttpStatus.OK);
    }
    
	@PreAuthorize("hasRole('UPDATE_IOSGEOLOCATION')")
    @RequestMapping(value = "/rest/device/updateiosgeolocation", method = RequestMethod.POST, headers="Accept=application/json")
    public ResponseEntity<String> updateIosGeoLocation(@ModelAttribute("uniqueIdentifier") String uniqueIdentifier, 
    		@ModelAttribute("longitude") String longitude, 
    		@ModelAttribute("latitude") String latitude) {
    	List<AbstractDevice> devices = deviceService.findByUniqueIdentifier(uniqueIdentifier);
    	for(int i = 0; i< devices.size(); i++){
    		IosDevice device = (IosDevice)devices.get(i);
        	if(device != null) {
        		device.setModified(DateTime.now());
        		device.setLongitude(Double.parseDouble(longitude));
            	device.setLatitude(Double.parseDouble(latitude));
            	deviceService.saveAndFlush(device);
            	return new ResponseEntity<>(HttpStatus.OK);
        	}
    	}
    	return new ResponseEntity<>(HttpStatus.NOT_MODIFIED);
    }
    
	@PreAuthorize("hasRole('UPDATE_ANDROIDGEOLOCATION')")
    @RequestMapping(value = "/rest/device/updateandroidgeolocation", method = RequestMethod.POST, headers="Accept=application/json")
    public ResponseEntity<String> updateAndroidGeoLocation(@ModelAttribute("serial") String serial, 
    		@ModelAttribute("longitude") String longitude, 
    		@ModelAttribute("latitude") String latitude) {
    	List<AbstractDevice> devices = deviceService.findBySerial(serial);
    	for(int i = 0; i< devices.size(); i++){
    		AndroidDevice device = (AndroidDevice)devices.get(i);
        	if(device != null) {
        		device.setModified(DateTime.now());
        		device.setLongitude(Double.parseDouble(longitude));
            	device.setLatitude(Double.parseDouble(latitude));
            	deviceService.saveAndFlush(device);
            	return new ResponseEntity<>(HttpStatus.OK);
        	}
    	}
    	return new ResponseEntity<>(HttpStatus.NOT_MODIFIED);
    }
    
	@PreAuthorize("hasRole('UPDATE_WINDOWSPHONEGEOLOCATION')")
    @RequestMapping(value = "/rest/device/updatewindowsphonegeolocation", method = RequestMethod.POST, headers="Accept=application/json")
    public ResponseEntity<String> updateWindowsPhoneGeoLocation(@ModelAttribute("deviceUniqueId") String deviceUniqueId, 
    		@ModelAttribute("longitude") String longitude, 
    		@ModelAttribute("latitude") String latitude) {
    	List<AbstractDevice> devices = deviceService.findByUniqueIdentifier(deviceUniqueId);
    	for(int i = 0; i< devices.size(); i++){
    		WindowsDevice device = (WindowsDevice)devices.get(i);
        	if(device != null) {
        		device.setModified(DateTime.now());
        		device.setLongitude(Double.parseDouble(longitude));
            	device.setLatitude(Double.parseDouble(latitude));
            	deviceService.saveAndFlush(device);
            	return new ResponseEntity<>(HttpStatus.OK);
        	}
    	}
    	return new ResponseEntity<>(HttpStatus.NOT_MODIFIED);
    }
}
