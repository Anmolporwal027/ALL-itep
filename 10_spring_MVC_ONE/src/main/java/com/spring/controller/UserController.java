package com.spring.controller;

import java.util.HashMap;  
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.spring.entity.User;
import com.spring.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

// Business logic call
// Data Model me daalta hai
// View name return karta hai
// Internal View Resolver ke Through
@Controller
public class UserController{
	
	private UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@GetMapping("/")
	public String indexPage(Model model) {
		model.addAttribute("message","Hello this is the index page ");
		return "index";
	}
	
	@GetMapping("/student")
    public String index(Model model) {
        model.addAttribute("message", "Student Portal | Using Controller");
        return "student";
    }
	
	@GetMapping("/about")
	public String aboutPage(Model model) {
		model.addAttribute("amessage","Hello this is the about page ");
		return "about";
	}
	
	@GetMapping("/register")
	public String register(Model model) {
		model.addAttribute("user", new User());
		return "register";
	}
	
	@PostMapping(value="/registerData",consumes="application/json",produces="application/json")
	@ResponseBody
	public Map<String,Object>registerUser(@Valid @RequestBody User u , BindingResult result){
		Map<String,Object>map = new HashMap<String,Object>();
	

		if(result.hasErrors()) {
			String fields[] = {"username","email","password","gender","hobbies","subject"};
			for (String field : fields) {
	            if (result.getFieldError(field) != null) {
	            	System.out.println(result.getFieldError(field).getDefaultMessage());
	                map.put("field", field);
	                map.put("message",
	                        result.getFieldError(field).getDefaultMessage());
	                map.put("status", 403); 
	                return map;
	            }
	        }
		}
		
		try {
			userService.addUser(u);
			System.out.println("User Added Successfully");
			map.put("status",201);
			map.put("message","User Added Successfully");
		}catch(Exception e) {
			map.put("status",500);
			map.put("message","Something went wrong");
			System.out.println(e);
		}
		return map;
	}
	
	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}
	
	@PostMapping("/loginData")
	public String loginPage(@ModelAttribute User obj,Model model,HttpServletRequest request) {
		boolean result = userService.checkLogin(obj.getEmail(),obj.getPassword());
		if(result) {
			System.out.println("User Logged in Successfully");
			HttpSession session = request.getSession();
			session.setAttribute("email",obj.getEmail());
			return "profile";
		}
		else {
			model.addAttribute("message","Credintials not matched");
			return "login";
		} 
	}
	
	@GetMapping("/viewList")
	public String viewList(Model model) {
		model.addAttribute("list",userService.getAllUser());
		return "viewUserList";
	}
	
	@GetMapping("/deleteUser")
	public String deleteUser(@RequestParam("uid") int id, Model model) {
		Boolean result = userService.deleteUser(id);
		if(result) {
			model.addAttribute("message", "User Deleted Successfullly");
			model.addAttribute("userList", userService.getAllUser());
		}else {
			model.addAttribute("message", "Error While Deleting User");
			model.addAttribute("userList", userService.getAllUser());
		}
		return "viewUserList";
	}
	
	@GetMapping("/updateUser")
	public String updateUser(@RequestParam("uid") int id, Model model) {
		User u = userService.getUserById(id);
		model.addAttribute("obj", u);
		
		return "updateUserFrom";
	}
	
	@PostMapping("/updateUserData")
	public String updateUser(@ModelAttribute User u , Model model) {
		userService.updateUser(u);
		
		model.addAttribute("message", "Data Updated Successfully");
		model.addAttribute("userList", userService.getAllUser());
		return "viewUserList"; 
	}
	
	@GetMapping("/logout")
	public String logout(Model model,HttpServletRequest request) {
		HttpSession session = request.getSession();
		session.setAttribute("email", null);
		session.invalidate();
		model.addAttribute("message", "Logout Successfull");
		return "login";
	}
}