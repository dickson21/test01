package com.javadevmap.basic.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.javadevmap.basic.domain.User;
import com.javadevmap.basic.repository.UserRepository;


@Service
public class UserServiceImpl implements UserService{
	@Autowired
	private UserRepository repository;
	
	public void add(User user) {
		repository.save(user);
	}
	
	public List<User> getList(){
		Sort sort = new Sort(Sort.Direction.DESC, "id");
		return repository.findAll(new PageRequest(0, 10, sort)).getContent();
	}
}
