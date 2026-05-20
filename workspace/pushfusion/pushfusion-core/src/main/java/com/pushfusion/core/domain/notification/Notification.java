package com.pushfusion.core.domain.notification;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;

import org.hibernate.annotations.Type;
import org.joda.time.DateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import sun.misc.BASE64Decoder;

import com.pushfusion.apns.APNS;
import com.pushfusion.apns.ApnsNotification;
import com.pushfusion.apns.ApnsService;
import com.pushfusion.core.domain.app.App;
import com.pushfusion.core.domain.device.AbstractDevice;
import com.pushfusion.core.domain.device.AndroidDevice;
import com.pushfusion.core.domain.device.DeviceType;
import com.pushfusion.core.domain.device.IosDevice;
import com.pushfusion.core.domain.device.WindowsDevice;
import com.pushfusion.gcm.Message;
import com.pushfusion.gcm.Result;
import com.pushfusion.gcm.Sender;

@Entity
public class Notification {
	@Id
	private String uuid;
	private String title;
	private String message;
	private String sound;
	private String badge;
	@ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
	private List<AbstractDevice> devices;
	@ManyToOne
	private App app;
	@Type(type = "org.jadira.usertype.dateandtime.joda.PersistentDateTime")
	private DateTime created;
	private boolean iosDevicesEnabled;
	private boolean androidDevicesEnabled;
	private boolean windowsPhoneDevicesEnabled;
	private boolean sandbox;
	private boolean enabled;
	
	@Transient
	final Logger logger = LoggerFactory.getLogger(Notification.class);
	
	public Notification() {
		this.uuid = UUID.randomUUID().toString();
		devices = new ArrayList<AbstractDevice>();
		created = DateTime.now();
	}
	
	public Notification(App app) {
		this.uuid = UUID.randomUUID().toString();
		this.app = app;
		devices = new ArrayList<AbstractDevice>();
		created = DateTime.now();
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

	public String getSound() {
		return sound;
	}

	public void setSound(String sound) {
		this.sound = sound;
	}

	public String getBadge() {
		return badge;
	}

	public void setBadge(String badge) {
		this.badge = badge;
	}

	public List<AbstractDevice> getDevices() {
		return devices;
	}

	public void setDevices(List<AbstractDevice> devices) {
		this.devices = devices;
	}
	
	public App getApp() {
		return app;
	}

	public void setApp(App app) {
		this.app = app;
	}

	public String getUuid() {
		return uuid;
	}
	
	public boolean send()
	{
		return send(false);
	}
	
	public DateTime getCreated() {
		return created;
	}

	public void setCreated(DateTime created) {
		this.created = created;
	}

	public boolean isIosDevicesEnabled() {
		return iosDevicesEnabled;
	}

	public void setIosDevicesEnabled(boolean iosDevicesEnabled) {
		this.iosDevicesEnabled = iosDevicesEnabled;
	}

	public boolean isAndroidDevicesEnabled() {
		return androidDevicesEnabled;
	}

	public void setAndroidDevicesEnabled(boolean androidDevicesEnabled) {
		this.androidDevicesEnabled = androidDevicesEnabled;
	}

	public boolean isWindowsPhoneDevicesEnabled() {
		return windowsPhoneDevicesEnabled;
	}

	public void setWindowsPhoneDevicesEnabled(boolean windowsPhoneDevicesEnabled) {
		this.windowsPhoneDevicesEnabled = windowsPhoneDevicesEnabled;
	}

	public boolean isSandbox() {
		return sandbox;
	}

	public void setSandbox(boolean sandbox) {
		this.sandbox = sandbox;
	}
	
	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	
	public boolean send(boolean sandbox)
	{
		boolean success = true;
		
		for(int i = 0; i < devices.size(); i++)
		{
			if(devices.get(i).getDeviceType() == DeviceType.ANDROID_DEVICE && app.getAndroidAppConfiguration() != null)
			{
				AndroidDevice device = (AndroidDevice) devices.get(i);
				Sender sender = new Sender(app.getAndroidAppConfiguration().getSenderId());
				Message message = new Message.Builder().addData("message", this.message).addData("title", this.title).build();
				try {
					Result result = sender.sendNoRetry(message, device.getRegistrationId());
					logger.info(result.toString());
				} catch (IOException e) {
					logger.error("Unable to send Android Push-Message: ", e);
					success = false;
				}
			}
			if(devices.get(i).getDeviceType() == DeviceType.IOS_DEVICE && app.getiOsAppConfiguration() != null)
			{
				IosDevice device = (IosDevice) devices.get(i);
				try {
					ApnsService service;
					if(sandbox)
					{
						BASE64Decoder baseDecoder = new BASE64Decoder();
						byte certFile[] = baseDecoder.decodeBuffer(app.getiOsAppConfiguration().getP12Sandbox());
						ByteArrayInputStream certFileStream = new ByteArrayInputStream(certFile);
						service = APNS.newService()
							.withCert(certFileStream, app.getiOsAppConfiguration().getP12SandboxPassword())
						    .withSandboxDestination()
						    .build();
					}
					else
					{
						BASE64Decoder baseDecoder = new BASE64Decoder();
						byte certFile[] = baseDecoder.decodeBuffer(app.getiOsAppConfiguration().getP12Production());
						ByteArrayInputStream certFileStream = new ByteArrayInputStream(certFile);
						service = APNS.newService()
							.withCert(certFileStream, app.getiOsAppConfiguration().getP12ProductionPassword())
						    .withProductionDestination()
						    .build();
					}
					String payload = APNS.newPayload()
						.badge(1)
						.alertBody(this.message)
						.build();
					ApnsNotification apnsNotification = service.push(device.getDeviceToken(), payload);
					logger.info(apnsNotification.toString());
				} catch (Exception e) {
					logger.error("Unable to send iOS Push-Message: ", e);
					success = false;
				}
			}
			if(devices.get(i).getDeviceType() == DeviceType.WINDOWS_DEVICE && app.getWindowsPhoneAppConfiguration() != null)
			{
				WindowsDevice device = (WindowsDevice)devices.get(i);
				/*
				try{
					MpnsService service = MPNS.newService().build();
					ToastNotification toast = MPNS.newNotification().toast().title(this.title).build();
					service.push(device.getPushChannelUri(), toast);
				}
				catch(NetworkIOException ex){
					log.error(ex);
				}
				*/
				
				try {
					String mes="<?xml version=\"1.0\" encoding=\"utf-8\"?>" +
			                "<wp:Notification xmlns:wp=\"WPNotification\">" +
			                "<wp:Toast>" +
			                     "<wp:Text1>" + this.title + "</wp:Text1>" +
			                     "<wp:Text2>" + this.message + "</wp:Text2>" +
			                     "<wp:Param>/Page2.xaml?NavigatedFrom=Toast Notification</wp:Param>" +
			                "</wp:Toast> " +
			             "</wp:Notification>";
					URLConnection connection = new URL(device.getPushChannelUri().trim()).openConnection();
					connection.setDoOutput(true); // Triggers POST.
					connection.setRequestProperty("ContentType", "text/xml");
					connection.setRequestProperty("ContentLength",mes.getBytes().length+"");
					connection.setRequestProperty("X-WindowsPhone-Target", "toast");
					connection.setRequestProperty("X-NotificationClass", "2");
					OutputStream output = connection.getOutputStream();
					try {
					     output.write(mes.getBytes(),0,mes.getBytes().length);
					} finally {
					     try { output.close(); } catch (IOException logOrIgnore) {}
					}
					logger.debug("Notification Status="+connection.getHeaderFields().get("X-NotificationStatus"));
					logger.debug("Subscription Status="+connection.getHeaderFields().get("X-SubscriptionStatus"));
					logger.debug("Device Connection Status="+connection.getHeaderFields().get("X-DeviceConnectionStatus"));
				} catch (Exception e) {
					logger.error(e.getMessage());
				}

			}
		}
		
		return success;
	}
}
