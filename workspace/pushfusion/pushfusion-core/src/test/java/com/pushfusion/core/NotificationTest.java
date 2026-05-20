package com.pushfusion.core;

import java.io.IOException;
import java.util.Date;
import java.util.Map;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestExecutionListeners;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.support.DependencyInjectionTestExecutionListener;
import org.springframework.test.context.transaction.TransactionalTestExecutionListener;
import org.springframework.transaction.annotation.Transactional;

import com.github.springtestdbunit.DbUnitTestExecutionListener;
import com.github.springtestdbunit.annotation.DatabaseSetup;
import com.pushfusion.apns.APNS;
import com.pushfusion.apns.ApnsService;
import com.pushfusion.apns.EnhancedApnsNotification;
import com.pushfusion.gcm.Message;
import com.pushfusion.gcm.Result;
import com.pushfusion.gcm.Sender;
import com.pushfusion.mpns.MPNS;
import com.pushfusion.mpns.MpnsNotification;
import com.pushfusion.mpns.MpnsService;
/*
@Transactional
@ContextConfiguration(locations = { 
  "/pushfusion-context.xml",
  "/test-properties.xml"})
@RunWith(SpringJUnit4ClassRunner.class)
@TestExecutionListeners({ DependencyInjectionTestExecutionListener.class,
  TransactionalTestExecutionListener.class,
  DbUnitTestExecutionListener.class })
@DatabaseSetup("/db-export.xml")*/
public class NotificationTest {
	private String windowsPhoneSubscriptionUri = "https://..../";
	private String androidServiceAuthenticationToken = "AIzaSyDkGm_dw5ik79d3K1LDDhGwGUxH9JxybFk";
	private String androidDeviceRegistrationID = "APA91bFgX0uLmHt1wcBuQUPYKJ2Ncngw_qpQIqCC7xTBxSAdn5NhJbOL2K_XHz2Hv1kXE0b4fdMcJcLT2V-mSYt1LQEytW6sGJ7fleCiCK8H-zOZGr_kdfBUTmjDgsXyoi1el7SWi9Q9YtsokcREZ_hKJy8pwfOQ1g";
	private String iOsCertificateP12 = "/certificates/iOSTestApp.p12";
	private String iOsCertificateP12Password = "pushfusion.com";
	private String iOsDeviceToken = "5eeae27265eb94396ac7485a01193572541f249effdb7a26c82c81b8dc440654";

	/*	 
	@Test
	public void testSendSimpleIosPushToTestApp() {
		try {
			 ApnsService service = APNS.newService()
			    .withCert(iOsCertificateP12, iOsCertificateP12Password)
			    .withSandboxDestination()
			    .build();
			 String payload = APNS.newPayload().alertBody("Can't be simpler than this!").build();
			 service.push(iOsDeviceToken, payload);
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}	 
	}
	
	@Test
	public void testSendCustomIosPushToTestApp() {
		try {
			 ApnsService service = APNS.newService()
				.withCert(iOsCertificateP12, iOsCertificateP12Password)
			    .withSandboxDestination()
			    .build();
			 String payload = APNS.newPayload()
				.badge(3)
				.customField("secret", "what do you think?")
				.localizedKey("GAME_PLAY_REQUEST_FORMAT")
				.localizedArguments("Jenna", "Frank")
				.actionKey("Play").build();
			 service.push(iOsDeviceToken, payload);
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}
	 }
	 
	 @Test
	 public void testSendEnhancedIosPushToTestApp() {
		 try {
			 ApnsService service = APNS.newService()
				.withCert(iOsCertificateP12, iOsCertificateP12Password)
			    .withSandboxDestination()
			    .build();
			 String payload = APNS.newPayload()
				.badge(3)
				.customField("secret", "what do you think?")
				.localizedKey("GAME_PLAY_REQUEST_FORMAT")
				.localizedArguments("Jenna", "Frank")
				.actionKey("Play").build();
			 EnhancedApnsNotification notification = new EnhancedApnsNotification(EnhancedApnsNotification.INCREMENT_ID(), //Next ID   ,
			     (int) (new Date().getTime() + 60 * 60), // Expire in one hour
			     iOsDeviceToken, // Device Token
			     payload);
			 service.push(notification);
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}
	 }
	 
	 @Test
	 public void testCallFeedbackServiceForInactiveDevices() {
		 try {
			 ApnsService service = APNS.newService()
				.withCert(iOsCertificateP12, iOsCertificateP12Password)
			    .withSandboxDestination()
			    .build();
			 Map<String, Date> inactiveDevices = service.getInactiveDevices();
			 for (String deviceToken : inactiveDevices.keySet()) {
			     Date inactiveAsOf = inactiveDevices.get(deviceToken);
			 }
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}
	 }
	 
	 @Test
	 public void testSendAndroidPushToTestApp() {
		Sender sender = new Sender(androidServiceAuthenticationToken);
		Message message = new Message.Builder().addData("message", "Dr Jason schwitzt bim kacke!").build();
		try {
			Result result = sender.sendNoRetry(message, androidDeviceRegistrationID);
		} catch (IOException e) {
			Assert.fail(e.getMessage());
		}
	 }
	 
	 @Test
	 public void testSendWindowsPhonePushToTestApp() {
		 try {
			 MpnsService service = MPNS.newService().build();
			 MpnsNotification notification = MPNS.newNotification().tile().count(2).build();
			 String subscriptionUri = windowsPhoneSubscriptionUri;
			 service.push(subscriptionUri, notification);
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}
	 }*/
}
