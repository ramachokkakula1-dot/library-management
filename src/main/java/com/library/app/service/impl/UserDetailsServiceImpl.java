package com.library.app.service.impl;

import java.util.Collections;
import java.util.Set;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.library.app.entity.Role;
import com.library.app.entity.User;
import com.library.app.repo.UserRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
	private final UserRepository userRepo;

	public UserDetailsServiceImpl(UserRepository userRepo) {
		this.userRepo = userRepo;
	}

	/*
	 * @Override public UserDetails loadUserByUsername(String username) throws
	 * UsernameNotFoundException { User u = userRepo.findByUsername(username)
	 * .orElseThrow(() -> new UsernameNotFoundException("User not found: " +
	 * username)); String[] authorities = u.getRoles().stream().map(r ->
	 * r.getName()).toArray(String[]::new); return
	 * org.springframework.security.core.userdetails.User.withUsername(u.getUsername
	 * ()) .password(u.getPassword()).authorities(authorities).build(); }
	 */

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User u = userRepo.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

		// ✅ Prevent NullPointerException on roles
		Set<Role> roles = u.getRoles() != null ? u.getRoles() : Collections.emptySet();

		String[] authorities = roles.stream().map(Role::getName).toArray(String[]::new);

		return org.springframework.security.core.userdetails.User.withUsername(u.getUsername())
				.password(u.getPassword()).authorities(authorities).build();
	}
	


}