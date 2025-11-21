package com.library.app.service;

import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.library.app.dto.RegisterRequest;
import com.library.app.entity.Role;
import com.library.app.entity.User;
import com.library.app.repo.RoleRepository;
import com.library.app.repo.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepo;
	private final RoleRepository roleRepo;
	private final PasswordEncoder passwordEncoder;

	public UserService(UserRepository userRepo, RoleRepository roleRepo, PasswordEncoder passwordEncoder) {
		this.userRepo = userRepo;
		this.roleRepo = roleRepo;
		this.passwordEncoder = passwordEncoder;
	}

	/*
	 * public User register(RegisterRequest req) { if
	 * (userRepo.existsByUsername(req.getUsername())) { throw new
	 * RuntimeException("Username already taken"); }
	 * 
	 * Role role = roleRepo.findByName("ROLE_USER") .orElseThrow(() -> new
	 * RuntimeException("Default ROLE_USER not found in DB")); User user = new
	 * User(); user.setUsername(req.getUsername());
	 * user.setPassword(passwordEncoder.encode(req.getPassword()));
	 * user.setRoles(Set.of(role)); return userRepo.save(user); }
	 */
	public User register(RegisterRequest req) {
		if (userRepo.existsByUsername(req.getUsername())) {
			throw new RuntimeException("Username already taken");
		}

		Role role = roleRepo.findByName("ROLE_USER")
				.orElseThrow(() -> new RuntimeException("Default ROLE_USER not found in DB"));

		User user = new User();
		user.setUsername(req.getUsername());
		user.setPassword(passwordEncoder.encode(req.getPassword()));
		user.setRoles(Set.of(role));

		return userRepo.save(user);
	}

	public User findByUsername(String username) {
		return userRepo.findByUsername(username).orElse(null);
	}
}