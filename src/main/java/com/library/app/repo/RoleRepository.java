package com.library.app.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.library.app.entity.Role;
@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
	//Role findByName(String name);
	 Optional<Role> findByName(String name);
}
