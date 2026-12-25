package com.javadevmap.basic.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javadevmap.basic.domain.User;


public interface UserRepository extends JpaRepository<User, Integer>{
	public User findById(int id);
	public User findByName(String name);
	public List<User> findByAgeBetween(int start,int end);
	public List<User> findByAgeLessThan(int age);
}
