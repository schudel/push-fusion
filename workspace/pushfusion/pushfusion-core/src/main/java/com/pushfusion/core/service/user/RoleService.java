package com.pushfusion.core.service.user;

import java.util.List;

import com.pushfusion.core.domain.user.Role;

public interface RoleService {
	public long count();
	public Role save( Role role );
	public List<Role> findAll();
	public Role findOne(String uuid);
	public int countRolesByName(String name);
	public void delete(Role role);
	public Role findRoleByName(String name);
}
