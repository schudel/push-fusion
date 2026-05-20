package com.pushfusion.core.repository.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.pushfusion.core.domain.user.User;

public interface UserRepository extends JpaRepository<User, String> {
	@Query(value = "SELECT u FROM User u WHERE u.username = :username")
	public User findUserByUsernam(@Param("username")String username);
	
	@Query(value = "SELECT COUNT(u.uuid) FROM User u WHERE u.username = :username")	
	public int countUsersByUsername(@Param("username")String username);
}
