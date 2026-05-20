package com.pushfusion.core.service.app;

import java.util.List;

import com.pushfusion.core.domain.app.WindowsPhoneAppConfiguration;

public interface WindowsPhoneAppConfigurationService {
	public WindowsPhoneAppConfiguration save(WindowsPhoneAppConfiguration windowsPhoneAppConfiguration);
	public List<WindowsPhoneAppConfiguration> findAll();
	public WindowsPhoneAppConfiguration findOne(String uuid);
	public long count();
	public void delete(WindowsPhoneAppConfiguration windowsPhoneAppConfiguration);
	public void delete(String uuid);
	public void deleteAll();
	public boolean exists(String uuid);
}
