package com.spring.controller;

import java.io.File;
import java.io.IOException;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;

import com.spring.dto.UserDto;
import com.spring.entity.UserEntity;
import com.spring.service.UserService;

@Controller
public class UserController {
	
	@Autowired
	Environment env;
	
	private UserService userService;
	public UserController(UserService userService) {
		this.userService=userService;
		System.out.println("Hittt");
	}
	
	@GetMapping("/")
	public String getIndex() {
		return "index";
	}
	
	@GetMapping("/uploadForm")
	public String getUploadForm(Model model) {
		return "uploadFromData";
	}
	
	@PostMapping("/uploadFromData")
	public String getFormData(@ModelAttribute UserDto user , Model model) throws IOException {
		MultipartFile file = user.getFile();
		String filepath = env.getProperty("upload.filepath");
		File uploadPath = new File(filepath);
		if(!uploadPath.exists()) 
			uploadPath.mkdir();
		
		String fileName = System.currentTimeMillis()+file.getOriginalFilename();
		File destination = new File(uploadPath,fileName);
		file.transferTo(destination);
		
		UserEntity userEntity = new UserEntity();
		userEntity.setUsername(user.getUsername());
		userEntity.setDescription(user.getDescription());
		userEntity.setFilename(fileName);
		
		userService.addUser(userEntity);
		model.addAttribute("message", "File Uploaded Successfully");
		return "uploadFromData";
		
	}
	@GetMapping("/viewAllList")
	public String viewAllList(Model model) {
		model.addAttribute("listData", userService.getAllUsers());
		return "viewAllList";
	}
}
