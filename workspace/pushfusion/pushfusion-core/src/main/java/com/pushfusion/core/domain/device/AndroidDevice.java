package com.pushfusion.core.domain.device;

import javax.persistence.Entity;


@Entity
public class AndroidDevice extends AbstractDevice {
	private String registrationId;
	private String board;
	private String bootloader;
	private String brand;
	private String cpuabi1;
	private String cpuabi2;
	private String industrialDesign;
	private String display;
	private String fingerprint;
	private String hardware;
	private String host;
	private String id;
	private String manufacturer;
	private String model;
	private String product;
	private String radioVersion;
	private String serial;
	private String tags;
	private String type;
	private String user;
	private String osVersion;
	private String osApiLevel;
	
	public AndroidDevice() {
		super();
		this.setDeviceType(DeviceType.ANDROID_DEVICE);
	}
	
	public String getRegistrationId() {
		return registrationId;
	}
	
	public void setRegistrationId(String registrationId) {
		this.registrationId = registrationId;
	}
	
	public String getBoard() {
		return board;
	}

	public void setBoard(String board) {
		this.board = board;
	}

	public String getBootloader() {
		return bootloader;
	}

	public void setBootloader(String bootloader) {
		this.bootloader = bootloader;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getCpuabi1() {
		return cpuabi1;
	}

	public void setCpuabi1(String cpuabi1) {
		this.cpuabi1 = cpuabi1;
	}

	public String getCpuabi2() {
		return cpuabi2;
	}

	public void setCpuabi2(String cpuabi2) {
		this.cpuabi2 = cpuabi2;
	}

	public String getIndustrialDesign() {
		return industrialDesign;
	}

	public void setIndustrialDesign(String industrialDesign) {
		this.industrialDesign = industrialDesign;
	}

	public String getDisplay() {
		return display;
	}

	public void setDisplay(String display) {
		this.display = display;
	}

	public String getFingerprint() {
		return fingerprint;
	}

	public void setFingerprint(String fingerprint) {
		this.fingerprint = fingerprint;
	}

	public String getHardware() {
		return hardware;
	}

	public void setHardware(String hardware) {
		this.hardware = hardware;
	}

	public String getHost() {
		return host;
	}

	public void setHost(String host) {
		this.host = host;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public String getRadioVersion() {
		return radioVersion;
	}

	public void setRadioVersion(String radioVersion) {
		this.radioVersion = radioVersion;
	}

	public String getSerial() {
		return serial;
	}

	public void setSerial(String serial) {
		this.serial = serial;
	}

	public String getTags() {
		return tags;
	}

	public void setTags(String tags) {
		this.tags = tags;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getOsVersion() {
		return osVersion;
	}

	public void setOsVersion(String osVersion) {
		this.osVersion = osVersion;
	}

	public String getOsApiLevel() {
		return osApiLevel;
	}

	public void setOsApiLevel(String osApiLevel) {
		this.osApiLevel = osApiLevel;
	}
}
