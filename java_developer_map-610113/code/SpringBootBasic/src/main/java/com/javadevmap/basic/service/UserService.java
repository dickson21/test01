package com.javadevmap.basic.service;

import java.util.List;

import com.javadevmap.basic.domain.User;

public interface UserService {
	public void add(User user);
	public List<User> getList();
}
