package com.jpmc.midascore.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Balance;
import com.jpmc.midascore.repository.UserRepository;

@RestController
public class UserController {
	
	@Autowired
	private UserRepository userRepository;
	
	@GetMapping("/balance")
	public Balance getbalance(@RequestParam long userId) {
		UserRecord user = userRepository.findById(userId);
        
        if (user == null) {
            return new Balance(0); // if user doesn't exist
        }
        return new Balance(user.getBalance());
	}
}
