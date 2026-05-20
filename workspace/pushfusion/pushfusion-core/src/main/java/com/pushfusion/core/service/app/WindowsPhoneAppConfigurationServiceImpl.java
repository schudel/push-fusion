package com.pushfusion.core.service.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pushfusion.core.domain.app.WindowsPhoneAppConfiguration;
import com.pushfusion.core.repository.app.WindowsPhoneAppConfigurationRepository;

@Service("windowsPhoneAppConfigurationService")
@Transactional
public class WindowsPhoneAppConfigurationServiceImpl implements WindowsPhoneAppConfigurationService {
	@Autowired
	WindowsPhoneAppConfigurationRepository windowsPhoneAppConfigurationRepository;
	  
	@Override
	public WindowsPhoneAppConfiguration save(WindowsPhoneAppConfiguration windowsPhoneAppConfiguration) {
		return windowsPhoneAppConfigurationRepository.save(windowsPhoneAppConfiguration);
	}
	
	@Override
	public List<WindowsPhoneAppConfiguration> findAll() {
		return windowsPhoneAppConfigurationRepository.findAll();
	}

	@Override
	public WindowsPhoneAppConfiguration findOne(String uuid) {
		return windowsPhoneAppConfigurationRepository.findOne(uuid);
	}

	@Override
	public long count() {
		return windowsPhoneAppConfigurationRepository.count();
	}

	@Override
	public void delete(String uuid) {
		windowsPhoneAppConfigurationRepository.delete(uuid);
	}

	@Override
	public void deleteAll() {
		windowsPhoneAppConfigurationRepository.deleteAll();
	}

	@Override
	public void delete(WindowsPhoneAppConfiguration windowsPhoneAppConfiguration) {
		windowsPhoneAppConfigurationRepository.delete(windowsPhoneAppConfiguration);
	}

	@Override
	public boolean exists(String uuid) {
		return windowsPhoneAppConfigurationRepository.exists(uuid);
	}
}
