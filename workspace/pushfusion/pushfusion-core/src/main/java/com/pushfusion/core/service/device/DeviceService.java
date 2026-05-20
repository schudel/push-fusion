package com.pushfusion.core.service.device;

import java.util.List;

import com.pushfusion.core.domain.app.App;
import com.pushfusion.core.domain.device.AbstractDevice;
import com.pushfusion.core.domain.device.DeviceType;

public interface DeviceService {
	public AbstractDevice save(AbstractDevice device);
	public AbstractDevice saveAndFlush(AbstractDevice device);
	public List<AbstractDevice> findAll();
	public AbstractDevice findOne(String uuid);
	public long count();
	public void delete(AbstractDevice device);
	public void delete(String uuid);
	public void deleteAll();
	public boolean exists(String uuid);
	public List<AbstractDevice> findByDeviceType(DeviceType deviceType);
	public List<AbstractDevice> findByDeviceToken(String deviceToken);
	public AbstractDevice findByDeviceTokenAndApp(String deviceToken, String appId);
	public List<AbstractDevice> findByUniqueIdentifier(String uniqueIdentifier);
	public AbstractDevice findByUniqueIdentifierAndApp(String uniqueIdentifier, String appId);
	public List<AbstractDevice> findBySerial(String serial);
	public AbstractDevice findBySerialAndApp(String serial, String appId);
	public long countByDeviceType(DeviceType deviceType);
	public long countByDeviceTypeAndEnabled(DeviceType deviceType);
	public long countByDeviceTypeAndDisabled(DeviceType deviceType);
	public List<AbstractDevice> findByApp(App app);
	public List<AbstractDevice> findByAppAndEnabledState(String appId, boolean enabled);
	public List<AbstractDevice> findByEnabledState(boolean enabled);
	public long countEnabled();
	public long countDisabled();
	public long countEnabledByApp(App app);
	public List<AbstractDevice> findEnabledByApp(App app);
	public long countEnabledByAppAndDeviceType(App app, DeviceType deviceType);
	public long countEnabledByAppAndDeviceType(String appId, DeviceType deviceType);
}
