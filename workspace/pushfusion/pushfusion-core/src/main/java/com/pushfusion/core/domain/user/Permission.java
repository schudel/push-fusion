package com.pushfusion.core.domain.user;

import java.util.UUID;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Transient;

import org.hibernate.annotations.Type;
import org.joda.time.DateTime;
import org.springframework.security.core.GrantedAuthority;

@Entity
public class Permission implements GrantedAuthority {
	@Transient
	private static final long serialVersionUID = -8378011959993301391L;
	@Id
	private String uuid;
	private String name;
	private String description;
	@Type(type = "org.jadira.usertype.dateandtime.joda.PersistentDateTime")
	private DateTime modified;
	
	public Permission() {
		this.uuid = UUID.randomUUID().toString();
		this.modified = DateTime.now();
	}
	
	public Permission(String uuid, String name, String description) {
		this.uuid = uuid;
		this.modified = DateTime.now();
		this.name = name;
		this.description = description;
	}

	public String getUuid() {
		return uuid;
	}
	
	public void setUuid(String uuid) {
		this.uuid = uuid;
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
	
	@Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Permission [name=");
        builder.append(name);
        builder.append("]");
        return builder.toString();
    }

	@Override
	public String getAuthority() {
		return name;
	}
	
	@Override
    public int hashCode() {
        return name.hashCode();
    }
}
