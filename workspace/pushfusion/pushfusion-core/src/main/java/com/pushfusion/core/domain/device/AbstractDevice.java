package com.pushfusion.core.domain.device;

import java.util.UUID;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import org.hibernate.annotations.Type;
import org.joda.time.DateTime;
import com.pushfusion.core.domain.app.App;

@Entity
public abstract class AbstractDevice {
	@Id
	private String uuid;
	private boolean enabled;
	@Type(type = "org.jadira.usertype.dateandtime.joda.PersistentDateTime")
	private DateTime modified;
	@Enumerated(EnumType.STRING)
	private DeviceType deviceType;
	@ManyToOne
	private App app;
	private double longitude;
	private double latitude;
	
	public AbstractDevice() {
		this.uuid = UUID.randomUUID().toString();
		this.enabled = true;
		this.modified = DateTime.now();
		this.longitude = 0.0;
		this.latitude = 0.0;
	}
	
	public String getUuid() {
		return uuid;
	}
	public boolean isEnabled() {
		return enabled;
	}
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	
	public DateTime getModified() {
		return modified;
	}
	public void setModified(DateTime modified) {
		this.modified = modified;
	}
	
	public DeviceType getDeviceType() {
		return deviceType;
	}

	public void setDeviceType(DeviceType deviceType) {
		this.deviceType = deviceType;
	}
	
	public App getApp() {
		return app;
	}

	public void setApp(App app) {
		this.app = app;
	}

	public double getLongitude() {
		return longitude;
	}

	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}

	public double getLatitude() {
		return latitude;
	}

	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}
}
