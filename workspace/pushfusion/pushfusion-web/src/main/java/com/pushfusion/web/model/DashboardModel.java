package com.pushfusion.web.model;

import java.util.List;

import com.pushfusion.core.domain.app.App;

public class DashboardModel {
	private long numberOfIosDevices;
	private long numberOfAndroidDevices;
	private long numberOfWindowsPhoneDevices;
	private long numberOfApps;
	private long numberOfSentNotifications;
	private String title;
	private String message;
	private long numberOfUsers;
	private long numberOfRoles;
	private long numberOfPermissions;
	private long numberOfSentiOSNotifications;
	private long numberOfSentAndroidNotifications;
	private long numberOfSentWindowsPhoneNotifications;
	private List<App> apps;
	
	public List<App> getApps() {
		return apps;
	}
	public void setApps(List<App> apps) {
		this.apps = apps;
	}
	public long getNumberOfIosDevices() {
		return numberOfIosDevices;
	}
	public void setNumberOfIosDevices(long numberOfIosDevices) {
		this.numberOfIosDevices = numberOfIosDevices;
	}
	public long getNumberOfAndroidDevices() {
		return numberOfAndroidDevices;
	}
	public void setNumberOfAndroidDevices(long numberOfAndroidDevices) {
		this.numberOfAndroidDevices = numberOfAndroidDevices;
	}
	public long getNumberOfWindowsPhoneDevices() {
		return numberOfWindowsPhoneDevices;
	}
	public void setNumberOfWindowsPhoneDevices(long numberOfWindowsPhoneDevices) {
		this.numberOfWindowsPhoneDevices = numberOfWindowsPhoneDevices;
	}
	public long getNumberOfApps() {
		return numberOfApps;
	}
	public void setNumberOfApps(long numberOfApps) {
		this.numberOfApps = numberOfApps;
	}
	public long getNumberOfSentNotifications() {
		return numberOfSentNotifications;
	}
	public void setNumberOfSentNotifications(long numberOfSentNotifications) {
		this.numberOfSentNotifications = numberOfSentNotifications;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public long getNumberOfUsers() {
		return numberOfUsers;
	}
	public void setNumberOfUsers(long numberOfUsers) {
		this.numberOfUsers = numberOfUsers;
	}
	public long getNumberOfRoles() {
		return numberOfRoles;
	}
	public void setNumberOfRoles(long numberOfRoles) {
		this.numberOfRoles = numberOfRoles;
	}
	public long getNumberOfPermissions() {
		return numberOfPermissions;
	}
	public void setNumberOfPermissions(long numberOfPermissions) {
		this.numberOfPermissions = numberOfPermissions;
	}
	public long getNumberOfSentiOSNotifications() {
		return numberOfSentiOSNotifications;
	}
	public void setNumberOfSentiOSNotifications(long numberOfSentiOSNotifications) {
		this.numberOfSentiOSNotifications = numberOfSentiOSNotifications;
	}
	public long getNumberOfSentAndroidNotifications() {
		return numberOfSentAndroidNotifications;
	}
	public void setNumberOfSentAndroidNotifications(
			long numberOfSentAndroidNotifications) {
		this.numberOfSentAndroidNotifications = numberOfSentAndroidNotifications;
	}
	public long getNumberOfSentWindowsPhoneNotifications() {
		return numberOfSentWindowsPhoneNotifications;
	}
	public void setNumberOfSentWindowsPhoneNotifications(
			long numberOfSentWindowsPhoneNotifications) {
		this.numberOfSentWindowsPhoneNotifications = numberOfSentWindowsPhoneNotifications;
	}
}
