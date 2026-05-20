package com.pushfusion.core.domain.device;

import javax.persistence.Entity;

@Entity
public class IosDevice extends AbstractDevice {
	private String deviceToken;
	private String uniqueIdentifier;
	private String name;
	private String model;
	private String systemVersion;
	
	public IosDevice() {
		super();
		this.setDeviceType(DeviceType.IOS_DEVICE);
	}
	
	public String getDeviceToken() {
		return deviceToken;
	}
	public void setDeviceToken(String deviceToken) {
		this.deviceToken = deviceToken;
	}
	public String getUniqueIdentifier() {
		return uniqueIdentifier;
	}
	public void setUniqueIdentifier(String uniqueIdentifier) {
		this.uniqueIdentifier = uniqueIdentifier;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getSystemVersion() {
		return systemVersion;
	}
	public void setSystemVersion(String systemVersion) {
		this.systemVersion = systemVersion;
	}
}
