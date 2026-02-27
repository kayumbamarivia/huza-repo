package com.jmv.userManagement.service;

import java.util.List;

import com.jmv.userManagement.model.LoginDto;
import com.jmv.userManagement.model.RegisterDto;
import com.jmv.userManagement.model.User;

public interface UserService {
    User login(LoginDto loginDto);
	User register(RegisterDto registerDto);
	List<User> getAllUsers();
	void deleteUserById(long id);
	User getUserById(long id);
	User updateUserById(User u, long id);
}
