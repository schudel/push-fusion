package com.pushfusion.core.service.user;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pushfusion.core.domain.user.Permission;
import com.pushfusion.core.domain.user.PermissionConstants;
import com.pushfusion.core.repository.user.PermissionRepository;

@Service("permissionService")
@Transactional
public class PermissionServiceImpl implements PermissionService {
	@Autowired
	PermissionRepository permissionRepository;
	  
	@Override
	public Permission save(Permission permission) {
		return permissionRepository.save(permission);
	}
	
	@Override
	public List<Permission> findAll() {
		return permissionRepository.findAll();
	}
	
	@Override
	public Permission findOne(String uuid) {
		return permissionRepository.findOne(uuid);
	}

	@Override
	public void updatePermissionsInDatabase() {
		// Permissions
		List<Permission> permissions = PermissionConstants.initializePermissionConstants();
		for(int i = 0; i < permissions.size(); i++) {
			Permission permission = findOne(permissions.get(i).getUuid());
			if(permission == null) {
				// add new permission
				save(permissions.get(i));
			}
			else {
				// update data
				permission.setDescription(permissions.get(i).getDescription());
				permission.setName(permissions.get(i).getName());
				save(permission);
			}
		}
	}

	@Override
	public Permission findPermissionByName(String name) {
		return permissionRepository.findPermissionByName(name);
	}

	@Override
	public long count() {
		return permissionRepository.count();
	}
}
