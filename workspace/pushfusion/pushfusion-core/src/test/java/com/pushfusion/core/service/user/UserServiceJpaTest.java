package com.pushfusion.core.service.user;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestExecutionListeners;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.support.DependencyInjectionTestExecutionListener;
import org.springframework.test.context.transaction.TransactionalTestExecutionListener;
import org.springframework.transaction.annotation.Transactional;

import com.github.springtestdbunit.DbUnitTestExecutionListener;
import com.github.springtestdbunit.annotation.DatabaseSetup;
import com.pushfusion.core.domain.user.Permission;
import com.pushfusion.core.domain.user.PermissionConstants;
import com.pushfusion.core.domain.user.Role;
import com.pushfusion.core.domain.user.User;
import com.pushfusion.core.utilities.EncryptionHelper;
/*
@Transactional
@ContextConfiguration(locations = { 
  "/pushfusion-context.xml",
  "/test-properties.xml"})
@RunWith(SpringJUnit4ClassRunner.class)
@TestExecutionListeners({ DependencyInjectionTestExecutionListener.class,
  TransactionalTestExecutionListener.class,
  DbUnitTestExecutionListener.class })
@DatabaseSetup("/db-export.xml")*/
public class UserServiceJpaTest {
	@Autowired
	UserService userService;
	@Autowired
	RoleService roleService;
	@Autowired
	PermissionService permissionService;
/*	  
	@Test
	public void testInitializeUser() {
		// Permissions
		List<Permission> permissions = PermissionConstants.initializePermissionConstants();
		for(int i = 0; i < permissions.size(); i++)
		{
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
		user.setUsername("Administrator");
		user.setEmail("benjamin.schudel@hf-ict.info");
		user.setPassword(EncryptionHelper.getEncryptedPassword("password"));
		user.setRoles(roles);
		List<User> users = new ArrayList<>();
		users.add(user);
	}*/
}
