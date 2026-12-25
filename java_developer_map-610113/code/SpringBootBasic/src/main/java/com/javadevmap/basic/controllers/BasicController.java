package com.javadevmap.basic.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.javadevmap.basic.ioc.IocAnimal;

@RestController
@RequestMapping("/SpringBoot")
public class BasicController {
	@Autowired
	private IocAnimal iocFish;
	
	@Autowired
	@Qualifier("iocTiger")
	private IocAnimal iocAnimal;
	
	@RequestMapping(value="/hello",method=RequestMethod.GET)
	public String hello() {
		return "******hello Spring Boot******";
	}
	
	@RequestMapping(value="/tiger",method=RequestMethod.GET)
	public IocAnimal getTiger() {
		return iocAnimal;
	}
	
	@RequestMapping(value="/fish",method=RequestMethod.GET)
	public IocAnimal getFish() {
		return iocFish;
	}
}
