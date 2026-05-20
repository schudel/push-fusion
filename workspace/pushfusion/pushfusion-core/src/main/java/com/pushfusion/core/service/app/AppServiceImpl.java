package com.pushfusion.core.service.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pushfusion.core.domain.app.AndroidAppConfiguration;
import com.pushfusion.core.domain.app.App;
import com.pushfusion.core.domain.app.IosAppConfiguration;
import com.pushfusion.core.domain.app.WindowsPhoneAppConfiguration;
import com.pushfusion.core.domain.device.AbstractDevice;
import com.pushfusion.core.domain.notification.Notification;
import com.pushfusion.core.repository.app.AppRepository;
import com.pushfusion.core.service.device.DeviceService;
import com.pushfusion.core.service.notification.NotificationService;

@Service("appService")
@Transactional
public class AppServiceImpl implements AppService {
	@Autowired
	AppRepository appRepository;
	@Autowired
	DeviceService deviceService;
	@Autowired
	NotificationService notificationService;
	@Autowired
	IosAppConfigurationService iosAppConfigurationService;
	@Autowired
	AndroidAppConfigurationService androidAppConfigurationService;
	@Autowired
	WindowsPhoneAppConfigurationService windowsPhoneAppConfigurationService;
	  
	@Override
	public App save(App app) {
		return appRepository.save(app);
	}
	
	@Override
	public App saveAndFlush(App app) {
		return appRepository.saveAndFlush(app);
	}
	
	@Override
	public List<App> findAll() {
		return appRepository.findAll();
	}

	@Override
	public App findOne(String uuid) {
		return appRepository.findOne(uuid);
	}

	@Override
	public long count() {
		return appRepository.count();
	}

	@Override
	public void delete(String uuid) {
		appRepository.delete(uuid);
	}

	@Override
	public void deleteAll() {
		appRepository.deleteAll();
	}

	@Override
	public void delete(App app) {
		appRepository.delete(app);
	}

	@Override
	public boolean exists(String uuid) {
		return appRepository.exists(uuid);
	}

	@Override
	public long countEnabled() {
		return appRepository.countEnabled();
	}

	@Override
	public long countDisabled() {
		return appRepository.countDisabled();
	}
	
	public void setArchived(App app, boolean state) {
		// set app state;
		app.setEnabled(!state);
		save(app);
		// Set device state
		List<AbstractDevice> devices = deviceService.findByApp(app);
		if(devices != null){
			for(int i = 0; i < devices.size(); i++) {
				AbstractDevice device = devices.get(i);
				device.setEnabled(!state);
				deviceService.save(device);
			}
		}
		// Set notification state
		List<Notification> notifications = notificationService.findByApp(app);
		if(notifications != null) {
			for(int i = 0; i < notifications.size(); i++) {
				Notification notification = notifications.get(i);
				notification.setEnabled(!state);
				notificationService.save(notification);
			}
		}
	}

	@Override
	public List<App> findByEnabledState(boolean enabled) {
		return appRepository.findByEnabledState(enabled);
	}

	@Override
	public void deleteWithDependencies(App app) {
		// Delete App Configurations
		IosAppConfiguration iosConf = app.getiOsAppConfiguration();
		if(iosConf != null){
			iosAppConfigurationService.delete(iosConf);
		}
		AndroidAppConfiguration androidConf = app.getAndroidAppConfiguration();
		if(androidConf != null){
			androidAppConfigurationService.delete(androidConf);
		}
		WindowsPhoneAppConfiguration windowsPhoneConf = app.getWindowsPhoneAppConfiguration();
		if(windowsPhoneConf != null){
			windowsPhoneAppConfigurationService.delete(windowsPhoneConf);
		}
		// Delete Notifications
		List<Notification> notifications = notificationService.findByApp(app);
		for(int i = 0; i < notifications.size(); i++) {
			Notification notification = notifications.get(i);
			notificationService.delete(notification);
		}
		// Delete Devices
		List<AbstractDevice> devices = deviceService.findByApp(app);
		if(devices != null){
			for(int i = 0; i < devices.size(); i++) {
				AbstractDevice device = devices.get(i);
				deviceService.delete(device);
			}
		}
		// Delete App
		delete(app);
	}
}
