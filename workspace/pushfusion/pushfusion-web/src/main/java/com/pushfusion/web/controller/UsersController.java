package com.pushfusion.web.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.joda.time.DateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pushfusion.core.domain.user.Permission;
import com.pushfusion.core.domain.user.Role;
import com.pushfusion.core.domain.user.User;
import com.pushfusion.core.service.user.PermissionService;
import com.pushfusion.core.service.user.RoleService;
import com.pushfusion.core.service.user.UserService;
import com.pushfusion.core.utilities.EncryptionHelper;
/**
 * Handles requests for the application home page.
 */
@Controller
public class UsersController {
	@Autowired
	UserService userService;
	@Autowired
	RoleService roleService;
	@Autowired
	PermissionService permissionService;
	
	@PreAuthorize("hasRole('READ_USERS')")
    @RequestMapping(value = "/users", method=RequestMethod.GET)
    public String getUsers(Model model) {
		model.addAttribute("user", new User());
		model.addAttribute("users", userService.findAll());
		model.addAttribute("role", new Role());
		model.addAttribute("roles", roleService.findAll());
		model.addAttribute("permissions", permissionService.findAll());
    	return "users";
    }
	
	@PreAuthorize("hasRole('READ_PROFILE')")
	@RequestMapping(value = "/profile", method=RequestMethod.GET)
    public String getProfile(Model model) {
		String activeUser = SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();
		model.addAttribute("user", userService.findUserByUsername(activeUser));
    	return "profile";
    }
	
	@PreAuthorize("hasRole('EDIT_PROFILE')")
	@RequestMapping(value = "/profile/save", method = RequestMethod.POST)
	@ResponseBody
	public boolean saveProfile(HttpServletRequest request, HttpServletResponse response) throws Exception {
		User user = null;
		String username = request.getParameter("username");
		String uuid = request.getParameter("uuid");
		User existingUser = userService.findUserByUsername(username);
		if(uuid != null && uuid.length() > 0) {
			user = userService.findOne(uuid);
		}
		if(user == null) {
			user = new User();
			if(existingUser != null){
				return false;
			}
		}
		else {
			if(!user.getUuid().equals(existingUser.getUuid())) {
				return false;
			}
		}
		user.setUsername(username);
		user.setAccountNonExpired(true);
		user.setAccountNonLocked(true);
		user.setCredentialsNonExpired(true);
		user.setEmail(request.getParameter("email"));
		user.setEnabled(true);
		user.setFirstname(request.getParameter("firstname"));
		user.setLastname(request.getParameter("lastname"));
		user.setModified(DateTime.now());
		String password = request.getParameter("password");
		if(password != null && password.length() > 0) {
			user.setPassword(EncryptionHelper.getEncryptedPassword(password));
		}
		userService.save(user);
		return true;
	}
	
	@PreAuthorize("hasRole('ADD_USER')")
	@RequestMapping(value = "/users/save", method = RequestMethod.POST)
	@ResponseBody
	public boolean saveUser(HttpServletRequest request, HttpServletResponse response) throws Exception {
		User user = null;
		String username = request.getParameter("username");
		String uuid = request.getParameter("uuid");
		User existingUser = userService.findUserByUsername(username);
		if(uuid != null && uuid.length() > 0) {
			user = userService.findOne(uuid);
		}
		if(user == null) {
			user = new User();
			if(existingUser != null){
				return false;
			}
		}
		else {
			if(!user.getUuid().equals(existingUser.getUuid())) {
				return false;
			}
		}
		user.setUsername(username);
		user.setAccountNonExpired(true);
		user.setAccountNonLocked(true);
		user.setCredentialsNonExpired(true);
		user.setEmail(request.getParameter("email"));
		user.setEnabled(true);
		user.setFirstname(request.getParameter("firstname"));
		user.setLastname(request.getParameter("lastname"));
		user.setModified(DateTime.now());
		String password = request.getParameter("password");
		if(password != null && password.length() > 0) {
			user.setPassword(EncryptionHelper.getEncryptedPassword(password));
		}
		userService.save(user);
		return true;
	}
	
	@PreAuthorize("hasRole('ADD_USER')")
	@RequestMapping(value = "/users/saveroles", method = RequestMethod.POST)
	@ResponseBody
	public void saveUserRoles(HttpServletRequest request, HttpServletResponse response) throws Exception {
		User user = null;
		String uuid = request.getParameter("uuid");
		if(uuid != null && uuid.length() > 0) {
			user = userService.findOne(request.getParameter("uuid"));
		}
		if(user == null){
			return;
		}
		List<Role> roles = new ArrayList<Role>();
		String rolesSting = request.getParameter("roles");
		String[] split = null;
		if(rolesSting.length() > 0) {
			rolesSting = rolesSting.substring(0, rolesSting.length() - 1);
			split = rolesSting.split(",");
		}
		else {
			roles = null;
		}
		
		if(split != null && split.length > 0) {
			for(int i = 0; i < split.length; i++){
				roles.add(roleService.findOne(split[i]));
			}
		}
		user.setRoles(roles);
		userService.save(user);
	}

	@PreAuthorize("hasRole('DELETE_USER')")
	@RequestMapping(value = "/users/delete", method = RequestMethod.POST)
	@ResponseBody
	public void deleteUser(HttpServletRequest request, HttpServletResponse response) throws Exception {
		User user = userService.findOne(request.getParameter("uuid"));
		userService.delete(user);
	}
	
	@PreAuthorize("hasRole('ADD_USER')")
	@RequestMapping(value = "/users/validateusername", method = RequestMethod.POST)
	@ResponseBody
	public boolean validateUsername(HttpServletRequest request, HttpServletResponse response) throws Exception {
		String username = request.getParameter("username");
		int countedUsers = userService.countUsersByUsername(username);
		if(countedUsers == 0){
			return true;
		}
		return false;
	}
	
	@PreAuthorize("hasRole('ADD_ROLE')")
	@RequestMapping(value = "/users/saverole", method = RequestMethod.POST)
	@ResponseBody
	public boolean saveRole(HttpServletRequest request, HttpServletResponse response) throws Exception {
		Role role = null;
		String rolename = request.getParameter("name");
		String uuid = request.getParameter("uuid");
		Role existingRole = roleService.findRoleByName(rolename);
		if(uuid != null && uuid.length() > 0) {
			role = roleService.findOne(uuid);
		}
		if(role == null) {
			role = new Role();
			if(existingRole != null){
				return false;
			}
		}
		else {
			if(!role.getUuid().equals(existingRole.getUuid())) {
				return false;
			}
		}
		role.setName(rolename);
		role.setDescription(request.getParameter("description"));
		role.setModified(DateTime.now());
		roleService.save(role);
		return true;
	}
	
	@PreAuthorize("hasRole('ADD_ROLE')")
	@RequestMapping(value = "/users/savepermissions", method = RequestMethod.POST)
	@ResponseBody
	public void saveRolePermissions(HttpServletRequest request, HttpServletResponse response) throws Exception {
		Role role = null;
		String uuid = request.getParameter("uuid");
		if(uuid != null && uuid.length() > 0) {
			role = roleService.findOne(uuid);
		}
		if(role == null){
			return;
		}
		List<Permission> permissions = new ArrayList<Permission>();
		String permissionSting = request.getParameter("permissions");
		String[] split = null;
		if(permissionSting.length() > 0) {
			permissionSting = permissionSting.substring(0, permissionSting.length() - 1);
			split = permissionSting.split(",");
		}
		else {
			permissions = null;
		}
		
		if(split != null && split.length > 0) {
			for(int i = 0; i < split.length; i++){
				permissions.add(permissionService.findOne(split[i]));
			}
		}
		role.setPermissions(permissions);
		roleService.save(role);
	}

	@PreAuthorize("hasRole('DELETE_ROLE')")
	@RequestMapping(value = "/users/deleterole", method = RequestMethod.POST)
	@ResponseBody
	public void deleteRole(HttpServletRequest request, HttpServletResponse response) throws Exception {
		Role role = roleService.findOne(request.getParameter("uuid"));
		roleService.delete(role);
	}
}
