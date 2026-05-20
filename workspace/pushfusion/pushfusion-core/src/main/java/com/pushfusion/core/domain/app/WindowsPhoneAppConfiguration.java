package com.pushfusion.core.domain.app;

import java.util.UUID;

import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Type;
import org.joda.time.DateTime;

@Entity
public class WindowsPhoneAppConfiguration {
	@Id 
	private String uuid;
	@Type(type = "org.jadira.usertype.dateandtime.joda.PersistentDateTime")
	private DateTime modified;
	private String pushChannelName;
	
	public WindowsPhoneAppConfiguration() {
		this.uuid = UUID.randomUUID().toString();
		this.modified = DateTime.now();
	}
	
	public String getUuid() {
		return uuid;
	}
	
	public DateTime getModified() {
		return modified;
	}

	public void setModified(DateTime modified) {
		this.modified = modified;
	}

	public String getPushChannelName() {
		return pushChannelName;
	}

	public void setPushChannelName(String pushChannelName) {
		this.pushChannelName = pushChannelName;
	}
}
