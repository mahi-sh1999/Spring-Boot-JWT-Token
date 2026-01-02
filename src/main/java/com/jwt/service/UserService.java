package com.jwt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jwt.entity.User;
import com.jwt.repository.UserRepositoy;

@Service
public class UserService {

	@Autowired
	UserRepositoy userRepositoy;

	@Autowired
	PasswordEncoder passwordEncoder;

	public User registerUser(User user) {

//		// retriev row password;
//
//		String rowPassword = user.getPassword();
//
//		// convert into encode
//		String encodeString = passwordEncoder.encode(rowPassword);
//
//		// set the set the role
//
	user.setRole("USER");
		
		user.setPassword(passwordEncoder.encode(user.getPassword()));

		return userRepositoy.save(user);

	}
}
