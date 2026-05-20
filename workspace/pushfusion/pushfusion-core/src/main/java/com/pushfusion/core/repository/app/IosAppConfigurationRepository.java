package com.pushfusion.core.repository.app;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pushfusion.core.domain.app.IosAppConfiguration;

public interface IosAppConfigurationRepository extends JpaRepository<IosAppConfiguration, String> {
}
