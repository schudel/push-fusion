package com.pushfusion.core.service.app;

import java.util.List;

import com.pushfusion.core.domain.app.IosAppConfiguration;

public interface IosAppConfigurationService {
	public IosAppConfiguration save(IosAppConfiguration iosAppConfiguration);
	public List<IosAppConfiguration> findAll();
	public IosAppConfiguration findOne(String uuid);
	public long count();
	public void delete(IosAppConfiguration iosAppConfiguration);
	public void delete(String uuid);
	public void deleteAll();
	public boolean exists(String uuid);
}
