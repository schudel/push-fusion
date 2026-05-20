package com.pushfusion.core.service.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pushfusion.core.domain.app.IosAppConfiguration;
import com.pushfusion.core.repository.app.IosAppConfigurationRepository;

@Service("iosAppConfigurationService")
@Transactional
public class IosAppConfigurationServiceImpl implements IosAppConfigurationService {
	@Autowired
	IosAppConfigurationRepository iosAppConfigurationRepository;
	  
	@Override
	public IosAppConfiguration save(IosAppConfiguration iosAppConfiguration) {
		return iosAppConfigurationRepository.save(iosAppConfiguration);
	}
	
	@Override
	public List<IosAppConfiguration> findAll() {
		return iosAppConfigurationRepository.findAll();
	}

	@Override
	public IosAppConfiguration findOne(String uuid) {
		return iosAppConfigurationRepository.findOne(uuid);
	}

	@Override
	public long count() {
		return iosAppConfigurationRepository.count();
	}

	@Override
	public void delete(String uuid) {
		iosAppConfigurationRepository.delete(uuid);
	}

	@Override
	public void deleteAll() {
		iosAppConfigurationRepository.deleteAll();
	}

	@Override
	public void delete(IosAppConfiguration iosAppConfiguration) {
		iosAppConfigurationRepository.delete(iosAppConfiguration);
	}

	@Override
	public boolean exists(String uuid) {
		return iosAppConfigurationRepository.exists(uuid);
	}
}
