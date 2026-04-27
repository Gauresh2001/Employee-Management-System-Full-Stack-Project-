package com.ems.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.dto.LoginRequest;
import com.ems.dto.LoginResponse;
import com.ems.security.JwtUtil;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

	@Autowired
	private AuthenticationManager Manager;
	
	@Autowired
	private JwtUtil util;
	
	@PostMapping("/login")
	public LoginResponse login(@RequestBody LoginRequest request) {
		Manager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

		

		String token = util.generateToken(request.getUsername());

		return new LoginResponse(token);
	}
	
}
