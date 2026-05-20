package com.pushfusion.core.service.user;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pushfusion.core.domain.user.Permission;
import com.pushfusion.core.domain.user.PermissionConstants;
import com.pushfusion.core.domain.user.Role;
import com.pushfusion.core.domain.user.User;
import com.pushfusion.core.repository.user.UserRepository;
import com.pushfusion.core.utilities.EncryptionHelper;

@Service("userService")
@Transactional
public class UserServiceImpl implements UserService {
	@Autowired
	UserRepository userRepository;
	@Autowired
	RoleService roleService;
	@Autowired
	PermissionService permissionService;
  
	@Override
	public User save(User user) {
		return userRepository.save(user);
	}

	@Override
	public List<User> findAll() {
		return userRepository.findAll();
	}

	@Override
	public User findOne(String uuid) {
		return userRepository.findOne(uuid);
	}
	
	@Override
	public long count() {
		return userRepository.count();
	}

	@Override
	public void delete(User user) {
		userRepository.delete(user);
	}

	@Override
	public void delete(String uuid) {
		userRepository.delete(uuid);
	}

	@Override
	public void deleteAll() {
		userRepository.deleteAll();
	}

	@Override
	public boolean exists(String uuid) {
		return userRepository.exists(uuid);
	}

	@Override
	public void initializeAdministrator() {
		// Permissions
		List<Permission> permissions = PermissionConstants.initializePermissionConstants();
		for(int i = 0; i < permissions.size(); i++) {
			permissionService.save(permissions.get(i));
		}
		// Role
		Role role = new Role();
		role.setName("AdministratorRole");
		role.setDescription("Default-Role for Administrators.");
		role.setPermissions(permissions);
		roleService.save(role);
		List<Role> roles = new ArrayList<>();
		roles.add(role);
		// User
		User user = new User();
		user.setUsername("admin");
		user.setEmail("administrator@pushfusion.com");
		// SECURITY: Replace CHANGE_ME with a strong password before initializing. Never commit real credentials.
		user.setPassword(EncryptionHelper.getEncryptedPassword("CHANGE_ME"));
		user.setAccountNonExpired(true);
		user.setAccountNonLocked(true);
		user.setCredentialsNonExpired(true);
		user.setFirstname("Push");
		user.setLastname("Fusion");
		user.setRoles(roles);
		userRepository.save(user);
	}

	@Override
	public User findUserByUsername(String username) {
		return userRepository.findUserByUsernam(username);
	}

	@Override
	public int countUsersByUsername(String username) {
		return userRepository.countUsersByUsername(username);
	}
}
