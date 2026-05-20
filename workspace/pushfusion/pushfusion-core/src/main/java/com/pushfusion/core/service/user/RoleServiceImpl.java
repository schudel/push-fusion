package com.pushfusion.core.service.user;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pushfusion.core.domain.user.Role;
import com.pushfusion.core.repository.user.RoleRepository;

@Service("roleService")
@Transactional
public class RoleServiceImpl implements RoleService {
	@Autowired
	RoleRepository roleRepository;
	  
	@Override
	public Role save(Role role) {
		return roleRepository.save(role);
	}
	
	@Override
	public List<Role> findAll() {
		return roleRepository.findAll();
	}
	
	@Override
	public Role findOne(String uuid) {
		return roleRepository.findOne(uuid);
	}

	@Override
	public long count() {
		return roleRepository.count();
	}

	@Override
	public int countRolesByName(String name) {
		return roleRepository.countRolesByName(name);
	}

	@Override
	public void delete(Role role) {
		roleRepository.delete(role);
	}

	@Override
	public Role findRoleByName(String name) {
		return roleRepository.findRoleByName(name);
	}
}
