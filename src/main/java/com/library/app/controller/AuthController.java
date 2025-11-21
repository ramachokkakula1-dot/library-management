package com.library.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.library.app.component.JwtUtil;
import com.library.app.dto.AuthRequest;
import com.library.app.dto.AuthResponse;
import com.library.app.dto.RegisterRequest;
import com.library.app.entity.User;
import com.library.app.service.UserService;
import com.library.app.service.impl.UserDetailsServiceImpl;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final UserService userService;

	@Autowired
	private AuthenticationManager authManager;

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private UserDetailsServiceImpl userDetailsService;

	public AuthController(AuthenticationManager authManager, UserService userService, JwtUtil jwtUtil) {
		this.authManager = authManager;
		this.userService = userService;
		this.jwtUtil = jwtUtil;
	}

	@PostMapping("/register")
	public ResponseEntity<User> register(@RequestBody RegisterRequest req) {
		User saved = userService.register(req);
		saved.setPassword(null);
		return ResponseEntity.ok(saved);
	}
	

	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest req) {
		try {
			Authentication authentication = authManager
					.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
			// UserDetails ud = (UserDetails) authentication.getPrincipal();
			UserDetails ud = userDetailsService.loadUserByUsername(req.getUsername());
			String token = jwtUtil.generateToken(ud);// .getUsername());
			return ResponseEntity.ok(new AuthResponse(token));
		} catch (BadCredentialsException ex) {
			return ResponseEntity.status(401).build();
		}
	}
}
