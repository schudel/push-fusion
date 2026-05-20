package com.pushfusion.core.service.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pushfusion.core.domain.app.AndroidAppConfiguration;
import com.pushfusion.core.repository.app.AndroidAppConfigurationRepository;

@Service("AndroidAppConfigurationService")
@Transactional
public class AndroidAppConfigurationServiceImpl implements AndroidAppConfigurationService {
	@Autowired
	AndroidAppConfigurationRepository androidAppConfigurationRepository;
	  
	@Override
	public AndroidAppConfiguration save(AndroidAppConfiguration androidAppConfiguration) {
		return androidAppConfigurationRepository.save(androidAppConfiguration);
	}
	
	@Override
	public List<AndroidAppConfiguration> findAll() {
		return androidAppConfigurationRepository.findAll();
	}

	@Override
	public AndroidAppConfiguration findOne(String uuid) {
		return androidAppConfigurationRepository.findOne(uuid);
	}

	@Override
	public long count() {
		return androidAppConfigurationRepository.count();
	}

	@Override
	public void delete(String uuid) {
		androidAppConfigurationRepository.delete(uuid);
	}

	@Override
	public void deleteAll() {
		androidAppConfigurationRepository.deleteAll();
	}

	@Override
	public void delete(AndroidAppConfiguration androidAppConfiguration) {
		androidAppConfigurationRepository.delete(androidAppConfiguration);
	}

	@Override
	public boolean exists(String uuid) {
		return androidAppConfigurationRepository.exists(uuid);
	}
}
