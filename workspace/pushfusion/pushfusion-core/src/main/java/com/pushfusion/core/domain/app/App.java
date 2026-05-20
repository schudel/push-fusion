package com.pushfusion.core.domain.app;

import java.util.List;
import java.util.UUID;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import org.hibernate.annotations.Type;
import org.joda.time.DateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.pushfusion.core.domain.user.Role;
import com.pushfusion.core.domain.user.User;

@Entity
public class App {
	@Id 
	private String uuid;
	private String name;
	private String description;
	@Lob
	private String image;
	@Type(type = "org.jadira.usertype.dateandtime.joda.PersistentDateTime")
	private DateTime modified;
	@OneToOne()
	private IosAppConfiguration iOsAppConfiguration;
	@OneToOne()
	private AndroidAppConfiguration androidAppConfiguration;
	@OneToOne()
	private WindowsPhoneAppConfiguration windowsPhoneAppConfiguration;
	private boolean enabled;
	@JsonIgnore
	@OneToMany()
	private List<User> users;
	@JsonIgnore
	@OneToMany()
	private List<Role> roles;
	
	public App() {
		this.uuid = UUID.randomUUID().toString();
		this.modified = DateTime.now();
		//iOsAppConfiguration = new IosAppConfiguration();
		//androidAppConfiguration = new AndroidAppConfiguration();
		//windowsAppConfiguration = new WindowsAppConfiguration();
	}

	public String getUuid() {
		return uuid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public DateTime getModified() {
		return modified;
	}

	public void setModified(DateTime modified) {
		this.modified = modified;
	}

	public IosAppConfiguration getiOsAppConfiguration() {
		return iOsAppConfiguration;
	}

	public void setiOsAppConfiguration(IosAppConfiguration iOsAppConfiguration) {
		this.iOsAppConfiguration = iOsAppConfiguration;
	}

	public AndroidAppConfiguration getAndroidAppConfiguration() {
		return androidAppConfiguration;
	}

	public void setAndroidAppConfiguration(AndroidAppConfiguration androidAppConfiguration) {
		this.androidAppConfiguration = androidAppConfiguration;
	}

	public WindowsPhoneAppConfiguration getWindowsPhoneAppConfiguration() {
		return windowsPhoneAppConfiguration;
	}

	public void setWindowsPhoneAppConfiguration(WindowsPhoneAppConfiguration windowsPhoneAppConfiguration) {
		this.windowsPhoneAppConfiguration = windowsPhoneAppConfiguration;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}
	
	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	
	public List<User> getUsers() {
		return users;
	}

	public void setUsers(List<User> users) {
		this.users = users;
	}

	public List<Role> getRoles() {
		return roles;
	}

	public void setRoles(List<Role> roles) {
		this.roles = roles;
	}
}
