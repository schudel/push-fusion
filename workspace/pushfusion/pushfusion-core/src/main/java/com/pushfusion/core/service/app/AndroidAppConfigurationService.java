package com.pushfusion.core.service.app;

import java.util.List;

import com.pushfusion.core.domain.app.AndroidAppConfiguration;

public interface AndroidAppConfigurationService {
	public AndroidAppConfiguration save(AndroidAppConfiguration androidAppConfiguration);
	public List<AndroidAppConfiguration> findAll();
	public AndroidAppConfiguration findOne(String uuid);
	public long count();
	public void delete(AndroidAppConfiguration androidAppConfiguration);
	public void delete(String uuid);
	public void deleteAll();
	public boolean exists(String uuid);
}
