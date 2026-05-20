package com.pushfusion.core.service.notification;

import java.util.List;

import com.pushfusion.core.domain.app.App;
import com.pushfusion.core.domain.notification.Notification;

public interface NotificationService {
  	public Notification save(Notification notification);
	public List<Notification> findAll();
	public Notification findOne(String uuid);
	public long count();
	public void delete(Notification notification);
	public void delete(String uuid);
	public void deleteAll();
	public boolean exists(String uuid);
	public List<Notification> findByApp(App app);
	public List<Notification> findByEnabledState(boolean enabled);
	public long countEnabled();
	public long countDisabled();
	public List<Notification> findByEnabledStateAndiOSPlattform(boolean enabled);
	public List<Notification> findByEnabledStateAndAndroidPlattform(boolean enabled);
	public List<Notification> findByEnabledStateAndWindowsPhonePlattform(boolean enabled);
	public int countEnabledStateAndiOSPlattform(boolean enabled);
	public int countEnabledStateAndAndroidPlattform(boolean enabled);
	public int countEnabledStateAndWindowsPhonePlattform(boolean enabled);
}
