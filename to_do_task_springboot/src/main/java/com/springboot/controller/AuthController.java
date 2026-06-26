package com.springboot.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.springboot.dto.AuthResponse;
import com.springboot.dto.LoginRequest;
import com.springboot.dto.RegisterRequest;
import com.springboot.entity.User;
import com.springboot.security.CustomUserDetailsService;
import com.springboot.security.JwtService;
import com.springboot.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	private final UserService userService;
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	private final CustomUserDetailsService customUserDetailsService;

	public AuthController(UserService userService, AuthenticationManager authenticationManager, JwtService jwtService,
			CustomUserDetailsService customUserDetailsService) {

		this.userService = userService;
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
		this.customUserDetailsService = customUserDetailsService;
	}

	@PostMapping("/register")
	public ResponseEntity<User> register(@RequestBody RegisterRequest request) {

		return new ResponseEntity<>(userService.register(request), HttpStatus.CREATED);
	}

	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {

		authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

		UserDetails userDetails = customUserDetailsService.loadUserByUsername(request.getEmail());
		String token = jwtService.generateToken(userDetails);
		return ResponseEntity.ok(AuthResponse.builder().token(token).build()

		);

	}

}