package com.pushfusion.core.service.device;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pushfusion.core.domain.app.App;
import com.pushfusion.core.domain.device.AbstractDevice;
import com.pushfusion.core.domain.device.DeviceType;
import com.pushfusion.core.repository.device.DeviceRepository;

@Service("deviceService")
@Transactional
public class DeviceServiceImpl implements DeviceService {
	@Autowired
	DeviceRepository deviceRepository;
	  
	@Override
	public AbstractDevice save(AbstractDevice device) {
		return deviceRepository.save(device);
	}
	
	@Override
	public AbstractDevice saveAndFlush(AbstractDevice device) {
		return deviceRepository.saveAndFlush(device);
	}
	
	@Override
	public List<AbstractDevice> findAll() {
		return deviceRepository.findAll();
	}
	
	@Override
	public AbstractDevice findOne(String uuid) {
		return deviceRepository.findOne(uuid);
	}

	@Override
	public long count() {
		return deviceRepository.count();
	}

	@Override
	public void delete(String uuid) {
		deviceRepository.delete(uuid);
	}

	@Override
	public void deleteAll() {
		deviceRepository.deleteAll();
	}

	@Override
	public void delete(AbstractDevice device) {
		deviceRepository.delete(device);
	}

	@Override
	public boolean exists(String uuid) {
		return deviceRepository.exists(uuid);
	}

	@Override
	public List<AbstractDevice> findByDeviceType(DeviceType deviceType) {
		return deviceRepository.findByDeviceType(deviceType);
	}

	@Override
	public List<AbstractDevice> findByDeviceToken(String deviceToken) {
		return deviceRepository.findByDeviceToken(deviceToken);
	}
	
	@Override
	public AbstractDevice findByDeviceTokenAndApp(String deviceToken, String appId) {
		return deviceRepository.findByDeviceTokenAndApp(deviceToken, appId);
	}
	
	
	@Override
	public List<AbstractDevice> findByUniqueIdentifier(String uniqueIdentifier) {
		return deviceRepository.findByUniqueIdentifier(uniqueIdentifier);
	}

	@Override
	public long countByDeviceType(DeviceType deviceType) {
		return deviceRepository.countByDeviceType(deviceType);
	}

	@Override
	public AbstractDevice findByUniqueIdentifierAndApp(String uniqueIdentifier, String appId) {
		return deviceRepository.findByUniqueIdentifierAndApp(uniqueIdentifier, appId);
	}

	@Override
	public List<AbstractDevice> findBySerial(String serial) {
		return deviceRepository.findBySerial(serial);
	}

	@Override
	public AbstractDevice findBySerialAndApp(String serial, String appId) {
		return deviceRepository.findBySerialAndApp(serial, appId);
	}

	@Override
	public List<AbstractDevice> findByApp(App app) {
		return deviceRepository.findByApp(app);
	}

	@Override
	public List<AbstractDevice> findByAppAndEnabledState(String appId, boolean enabled) {
		return deviceRepository.findByAppAndEnabledState(appId, enabled);
	}

	@Override
	public List<AbstractDevice> findByEnabledState(boolean enabled) {
		return deviceRepository.findByEnabledState(enabled);
	}

	@Override
	public long countEnabled() {
		return deviceRepository.countEnabled();
	}

	@Override
	public long countDisabled() {
		return deviceRepository.countDisabled();
	}

	@Override
	public long countByDeviceTypeAndEnabled(DeviceType deviceType) {
		return deviceRepository.countByDeviceTypeAndEnabled(deviceType);
	}

	@Override
	public long countByDeviceTypeAndDisabled(DeviceType deviceType) {
		return deviceRepository.countByDeviceTypeAndDisabled(deviceType);
	}

	@Override
	public long countEnabledByApp(App app) {
		return deviceRepository.countEnabledByApp(app);
	}

	@Override
	public List<AbstractDevice> findEnabledByApp(App app) {
		return deviceRepository.findEnabledByApp(app);
	}

	@Override
	public long countEnabledByAppAndDeviceType(App app, DeviceType deviceType) {
		return countEnabledByAppAndDeviceType(app, deviceType);
	}

	@Override
	public long countEnabledByAppAndDeviceType(String appId, DeviceType deviceType) {
		return countEnabledByAppAndDeviceType(appId, deviceType);
	}
}
