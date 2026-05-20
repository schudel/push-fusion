package com.pushfusion.core.domain.app;

import java.util.UUID;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;

import org.hibernate.annotations.Type;
import org.joda.time.DateTime;

@Entity
public class IosAppConfiguration {
	@Id 
	private String uuid;
	@Type(type = "org.jadira.usertype.dateandtime.joda.PersistentDateTime")
	private DateTime modified;
	@Lob
	private String p12Sandbox;
	@Lob
	private String p12Production;
	private String p12SandboxPassword;
	private String p12ProductionPassword;
	
	public IosAppConfiguration() {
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

	public String getP12Sandbox() {
		return p12Sandbox;
	}

	public void setP12Sandbox(String p12Sandbox) {
		this.p12Sandbox = p12Sandbox;
	}

	public String getP12Production() {
		return p12Production;
	}

	public void setP12Production(String p12Production) {
		this.p12Production = p12Production;
	}

	public String getP12SandboxPassword() {
		return p12SandboxPassword;
	}

	public void setP12SandboxPassword(String p12SandboxPassword) {
		this.p12SandboxPassword = p12SandboxPassword;
	}

	public String getP12ProductionPassword() {
		return p12ProductionPassword;
	}

	public void setP12ProductionPassword(String p12ProductionPassword) {
		this.p12ProductionPassword = p12ProductionPassword;
	}
}
