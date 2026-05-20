package com.pushfusion.core.repository.app;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.pushfusion.core.domain.app.App;

public interface AppRepository extends JpaRepository<App, String> {
	@Query(value = "SELECT COUNT(a.uuid) FROM App a WHERE a.enabled = 1")
	public long countEnabled();
	
	@Query(value = "SELECT COUNT(a.uuid) FROM App a WHERE a.enabled = 0")
	public long countDisabled();
	
	@Query(value = "SELECT a FROM App a WHERE a.enabled = :enabled")
	public List<App> findByEnabledState(@Param("enabled")boolean enabled);
}
