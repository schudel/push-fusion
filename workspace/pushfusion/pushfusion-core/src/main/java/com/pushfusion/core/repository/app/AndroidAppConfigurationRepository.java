package com.pushfusion.core.repository.app;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pushfusion.core.domain.app.AndroidAppConfiguration;

public interface AndroidAppConfigurationRepository extends JpaRepository<AndroidAppConfiguration, String> {
}
