package com.pushfusion.core.domain.app;

import java.util.UUID;

import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Type;
import org.joda.time.DateTime;

@Entity
public class AndroidAppConfiguration {
	@Id 
	private String uuid;
	@Type(type = "org.jadira.usertype.dateandtime.joda.PersistentDateTime")
	private DateTime modified;
	private String senderId;
	
	public AndroidAppConfiguration(){
		this.uuid = UUID.randomUUID().toString();
		this.modified = DateTime.now();
	}
	
	public String getSenderId() {
		return senderId;
	}

	public void setSenderId(String senderId) {
		this.senderId = senderId;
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
}
