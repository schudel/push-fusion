package com.pushfusion.core.service.user;

import java.util.List;

import com.pushfusion.core.domain.user.Permission;

public interface PermissionService {
	public long count();
	public Permission save( Permission permission );
	public List<Permission> findAll();
	public Permission findOne(String uuid);
	public void updatePermissionsInDatabase();
	public Permission findPermissionByName(String name);
}
