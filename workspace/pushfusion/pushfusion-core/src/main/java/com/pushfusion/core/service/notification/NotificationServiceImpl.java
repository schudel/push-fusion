package com.pushfusion.core.service.notification;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pushfusion.core.domain.app.App;
import com.pushfusion.core.domain.notification.Notification;
import com.pushfusion.core.repository.notification.NotificationRepository;

@Service("notificationService")
@Transactional
public class NotificationServiceImpl implements NotificationService {
	@Autowired
	NotificationRepository notificationRepository;
	  
	@Override
	public Notification save(Notification notification) {
		return notificationRepository.save(notification);
	}
	
	@Override
	public List<Notification> findAll() {
		return notificationRepository.findAll();
	}
	
	@Override
	public Notification findOne(String uuid) {
		return notificationRepository.findOne(uuid);
	}

	@Override
	public long count() {
		return notificationRepository.count();
	}

	@Override
	public void delete(String uuid) {
		notificationRepository.delete(uuid);
	}

	@Override
	public void deleteAll() {
		notificationRepository.deleteAll();
	}

	@Override
	public void delete(Notification notification) {
		notificationRepository.delete(notification);
	}

	@Override
	public boolean exists(String uuid) {
		return notificationRepository.exists(uuid);
	}

	@Override
	public List<Notification> findByApp(App app) {
		return notificationRepository.findByApp(app);
	}

	@Override
	public List<Notification> findByEnabledState(boolean enabled) {
		return notificationRepository.findByEnabledState(enabled);
	}

	@Override
	public long countEnabled() {
		return notificationRepository.countEnabled();
	}

	@Override
	public long countDisabled() {
		return notificationRepository.countDisabled();
	}

	@Override
	public List<Notification> findByEnabledStateAndiOSPlattform(boolean enabled) {
		return notificationRepository.findByEnabledStateAndiOSPlattform(enabled);
	}

	@Override
	public List<Notification> findByEnabledStateAndAndroidPlattform(boolean enabled) {
		return notificationRepository.findByEnabledStateAndAndroidPlattform(enabled);
	}

	@Override
	public List<Notification> findByEnabledStateAndWindowsPhonePlattform(boolean enabled) {
		return notificationRepository.findByEnabledStateAndWindowsPhonePlattform(enabled);
	}

	@Override
	public int countEnabledStateAndiOSPlattform(boolean enabled) {
		return notificationRepository.countEnabledStateAndiOSPlattform(enabled);
	}

	@Override
	public int countEnabledStateAndAndroidPlattform(boolean enabled) {
		return notificationRepository.countEnabledStateAndAndroidPlattform(enabled);
	}

	@Override
	public int countEnabledStateAndWindowsPhonePlattform(boolean enabled) {
		return notificationRepository.countEnabledStateAndWindowsPhonePlattform(enabled);
	}
}
