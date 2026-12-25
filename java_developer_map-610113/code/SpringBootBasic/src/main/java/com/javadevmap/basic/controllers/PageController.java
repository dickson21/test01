package com.javadevmap.basic.controllers;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.javadevmap.basic.domain.User;
import com.javadevmap.basic.service.UserService;


@Controller
@RequestMapping(value="/page")
public class PageController {
	
	@Autowired
	private UserService userService;
	
	@RequestMapping(value="/welcome")
	public ModelAndView welcome() {
		ModelAndView modelAndView = new ModelAndView("welcome");
		return modelAndView;
	}
	
	@RequestMapping(value="/createuser")
	public ModelAndView createUser() {
		ModelAndView modelAndView = new ModelAndView("createuser");
		modelAndView.addObject("user",new User());
		return modelAndView;
	}
	
//	@RequestMapping(value="/save")
//	public ModelAndView save(@ModelAttribute User user) {
//		userService.add(user);
//		List<User> list = userService.getList();
//		ModelAndView modelAndView = new ModelAndView("save");
//		modelAndView.addObject("list", list);
//		return modelAndView;
//	}
	
	@RequestMapping(value="/save")
	public ModelAndView save(@Valid User user,BindingResult result,Model model) {
		if(result!=null && result.hasErrors()) {			
			ModelAndView modelAndView = new ModelAndView("createuser");
			modelAndView.addObject(model);
			return modelAndView;
		}else {
			userService.add(user);
			List<User> list = userService.getList();
			ModelAndView modelAndView = new ModelAndView("save");
			modelAndView.addObject("list", list);
			return modelAndView;
		}
	}
}
