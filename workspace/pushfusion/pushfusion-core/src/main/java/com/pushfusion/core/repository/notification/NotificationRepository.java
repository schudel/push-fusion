package com.pushfusion.core.repository.notification;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.pushfusion.core.domain.app.App;
import com.pushfusion.core.domain.notification.Notification;

public interface NotificationRepository extends JpaRepository<Notification, String> {
	@Query(value = "SELECT n FROM Notification n WHERE n.app = :app")
	public List<Notification> findByApp(@Param("app")App app);
	
	@Query(value = "SELECT n FROM Notification n WHERE n.enabled = :enabled")
	public List<Notification> findByEnabledState(@Param("enabled")boolean enabled);
	
	@Query(value = "SELECT COUNT(n.uuid) FROM Notification n WHERE n.enabled = 1")
	public long countEnabled();
	
	@Query(value = "SELECT COUNT(n.uuid) FROM Notification n WHERE n.enabled = 0")
	public long countDisabled();
	
	@Query(value = "SELECT n FROM Notification n WHERE n.enabled = :enabled AND n.iosDevicesEnabled = 1")
	public List<Notification> findByEnabledStateAndiOSPlattform(@Param("enabled")boolean enabled);
	
	@Query(value = "SELECT n FROM Notification n WHERE n.enabled = :enabled AND n.androidDevicesEnabled = 1")
	public List<Notification> findByEnabledStateAndAndroidPlattform(@Param("enabled")boolean enabled);
	
	@Query(value = "SELECT n FROM Notification n WHERE n.enabled = :enabled AND n.windowsPhoneDevicesEnabled = 1")
	public List<Notification> findByEnabledStateAndWindowsPhonePlattform(@Param("enabled")boolean enabled);
	
	@Query(value = "SELECT COUNT(n.uuid) FROM Notification n WHERE n.enabled = :enabled AND n.iosDevicesEnabled = 1")
	public int countEnabledStateAndiOSPlattform(@Param("enabled")boolean enabled);
	
	@Query(value = "SELECT COUNT(n.uuid) FROM Notification n WHERE n.enabled = :enabled AND n.androidDevicesEnabled = 1")
	public int countEnabledStateAndAndroidPlattform(@Param("enabled")boolean enabled);
	
	@Query(value = "SELECT COUNT(n.uuid) FROM Notification n WHERE n.enabled = :enabled AND n.windowsPhoneDevicesEnabled = 1")
	public int countEnabledStateAndWindowsPhonePlattform(@Param("enabled")boolean enabled);
}
