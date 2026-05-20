package com.pushfusion.core.repository.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.pushfusion.core.domain.user.Role;

public interface RoleRepository extends JpaRepository<Role, String> {
	
	@Query(value = "SELECT COUNT(r.uuid) FROM Role r WHERE r.name = :name")	
	public int countRolesByName(@Param("name")String name);
	
	@Query(value = "SELECT r FROM Role r WHERE r.name = :name")	
	public Role findRoleByName(@Param("name")String name);
}
