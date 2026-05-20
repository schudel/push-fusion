package com.pushfusion.core.domain.device;

import javax.persistence.Entity;

@Entity
public class WindowsDevice extends AbstractDevice {
	private String pushChannelUri;
	private String manufacturer;
	private String deviceName;
	private String firmwareVersion;
	private String hardwareVersion;
	private String totalMemory;
	private String platform;
	private String osVersion;
	private String originalMobileOperatorName;
	private String uniqueIdentifier;
	
	public WindowsDevice() {
		super();
		this.setDeviceType(DeviceType.WINDOWS_DEVICE);
	}

	public String getPushChannelUri() {
		return pushChannelUri;
	}

	public void setPushChannelUri(String pushChannelUri) {
		this.pushChannelUri = pushChannelUri;
	}

	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	public String getDeviceName() {
		return deviceName;
	}

	public void setDeviceName(String deviceName) {
		this.deviceName = deviceName;
	}

	public String getFirmwareVersion() {
		return firmwareVersion;
	}

	public void setFirmwareVersion(String firmwareVersion) {
		this.firmwareVersion = firmwareVersion;
	}

	public String getHardwareVersion() {
		return hardwareVersion;
	}

	public void setHardwareVersion(String hardwareVersion) {
		this.hardwareVersion = hardwareVersion;
	}

	public String getTotalMemory() {
		return totalMemory;
	}

	public void setTotalMemory(String totalMemory) {
		this.totalMemory = totalMemory;
	}
	
	public String getPlatform() {
		return platform;
	}

	public void setPlatform(String platform) {
		this.platform = platform;
	}

	public String getOsVersion() {
		return osVersion;
	}

	public void setOsVersion(String osVersion) {
		this.osVersion = osVersion;
	}

	public String getOriginalMobileOperatorName() {
		return originalMobileOperatorName;
	}

	public void setOriginalMobileOperatorName(String originalMobileOperatorName) {
		this.originalMobileOperatorName = originalMobileOperatorName;
	}

	public String getUniqueIdentifier() {
		return uniqueIdentifier;
	}

	public void setUniqueIdentifier(String uniqueIdentifier) {
		this.uniqueIdentifier = uniqueIdentifier;
	}
}
