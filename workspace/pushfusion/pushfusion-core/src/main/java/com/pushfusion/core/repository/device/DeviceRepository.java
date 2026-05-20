package com.pushfusion.core.repository.device;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.pushfusion.core.domain.app.App;
import com.pushfusion.core.domain.device.AbstractDevice;
import com.pushfusion.core.domain.device.DeviceType;

public interface DeviceRepository extends JpaRepository<AbstractDevice, String> {
	@Query(value = "SELECT d FROM AbstractDevice d WHERE d.deviceType = :deviceType")	
	public List<AbstractDevice> findByDeviceType(@Param("deviceType")DeviceType deviceType);
	
	@Query(value = "SELECT d FROM AbstractDevice d WHERE d.deviceToken = :deviceToken")	
	public List<AbstractDevice> findByDeviceToken(@Param("deviceToken")String deviceToken);
	
	@Query(value = "SELECT d FROM AbstractDevice d WHERE d.deviceToken = :deviceToken AND d.app.uuid = :appId")	
	public AbstractDevice findByDeviceTokenAndApp(@Param("deviceToken")String deviceToken, @Param("appId")String appId);
	
	@Query(value = "SELECT d FROM AbstractDevice d WHERE d.uniqueIdentifier = :uniqueIdentifier")	
	public List<AbstractDevice> findByUniqueIdentifier(@Param("uniqueIdentifier")String uniqueIdentifier);
	
	@Query(value = "SELECT d FROM AbstractDevice d WHERE d.uniqueIdentifier = :uniqueIdentifier AND d.app.uuid = :appId")
	public AbstractDevice findByUniqueIdentifierAndApp(@Param("uniqueIdentifier")String uniqueIdentifier, @Param("appId")String appId);
	
	@Query(value = "SELECT d FROM AbstractDevice d WHERE d.serial = :serial")	
	public List<AbstractDevice> findBySerial(@Param("serial")String serial);
	
	@Query(value = "SELECT d FROM AbstractDevice d WHERE d.serial = :serial AND d.app.uuid = :appId")
	public AbstractDevice findBySerialAndApp(@Param("serial")String serial, @Param("appId")String appId);
	
	@Query(value = "SELECT COUNT(d.uuid) FROM AbstractDevice d WHERE d.deviceType = :type")	
	public long countByDeviceType(@Param("type")DeviceType deviceType);
	
	@Query(value = "SELECT COUNT(d.uuid) FROM AbstractDevice d WHERE d.deviceType = :type AND d.enabled = 1")	
	public long countByDeviceTypeAndEnabled(@Param("type")DeviceType deviceType);
	
	@Query(value = "SELECT COUNT(d.uuid) FROM AbstractDevice d WHERE d.deviceType = :type AND d.enabled = 0")	
	public long countByDeviceTypeAndDisabled(@Param("type")DeviceType deviceType);
	
	@Query(value = "SELECT d FROM AbstractDevice d WHERE d.app = :app")
	public List<AbstractDevice> findByApp(@Param("app")App app);
	
	@Query(value = "SELECT d FROM AbstractDevice d WHERE d.app.uuid = :appId AND d.enabled = :enabled")
	public List<AbstractDevice> findByAppAndEnabledState(@Param("appId")String appId, @Param("enabled")boolean enabled);
	
	@Query(value = "SELECT d FROM AbstractDevice d WHERE d.enabled = :enabled")
	public List<AbstractDevice> findByEnabledState(@Param("enabled")boolean enabled);
	
	@Query(value = "SELECT COUNT(d.uuid) FROM AbstractDevice d WHERE d.enabled = 1")
	public long countEnabled();
	
	@Query(value = "SELECT COUNT(d.uuid) FROM AbstractDevice d WHERE d.enabled = 0")
	public long countDisabled();
	
	@Query(value = "SELECT COUNT(d.uuid) FROM AbstractDevice d WHERE d.enabled = 1 AND d.app = :app")
	public long countEnabledByApp(@Param("app")App app);
	
	@Query(value = "SELECT d FROM AbstractDevice d WHERE d.enabled = 1 AND d.app = :app")
	public List<AbstractDevice> findEnabledByApp(@Param("app")App app);
	
	@Query(value = "SELECT COUNT(d.uuid) FROM AbstractDevice d WHERE d.enabled = 1 AND d.app = :app AND d.deviceType = :type")
	public long countEnabledByAppAndDeviceType(@Param("app")App app, @Param("type")DeviceType deviceType);
	
	@Query(value = "SELECT COUNT(d.uuid) FROM AbstractDevice d WHERE d.enabled = 1 AND d.app.uuid = :appId AND d.deviceType = :type")
	public long countEnabledByAppAndDeviceType(@Param("appId")String appId, @Param("type")DeviceType deviceType);
}
