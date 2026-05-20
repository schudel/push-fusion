package com.pushfusion.core.repository.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.pushfusion.core.domain.user.Permission;

public interface PermissionRepository extends JpaRepository<Permission, String> {
	@Query(value = "SELECT p FROM Permission p WHERE p.name = :name")
	public Permission findPermissionByName(@Param("name")String name);
}
