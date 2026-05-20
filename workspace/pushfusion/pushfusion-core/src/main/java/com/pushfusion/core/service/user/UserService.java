package com.pushfusion.core.service.user;

import java.util.List;

import com.pushfusion.core.domain.user.User;

public interface UserService {
	public User save(User user);
	public List<User> findAll();
	public User findOne(String uuid);
	public long count();
	public void delete(User user);
	public void delete(String uuid);
	public void deleteAll();
	public boolean exists(String uuid);
	public void initializeAdministrator();
	public User findUserByUsername(String username);
	public int countUsersByUsername(String username);
}
