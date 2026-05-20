package com.pushfusion.core.service.app;

import java.util.List;

import com.pushfusion.core.domain.app.App;

public interface AppService {
	public App save(App app);
	public App saveAndFlush(App app);
	public List<App> findAll();
	public App findOne(String uuid);
	public long count();
	public void delete(App app);
	public void delete(String uuid);
	public void deleteAll();
	public void deleteWithDependencies(App app);
	public boolean exists(String uuid);
	public long countEnabled();
	public long countDisabled();
	public void setArchived(App app, boolean state);
	public List<App> findByEnabledState(boolean enabled);
}
