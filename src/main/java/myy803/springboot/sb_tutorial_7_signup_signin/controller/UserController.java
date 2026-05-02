package myy803.springboot.sb_tutorial_7_signup_signin.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import myy803.springboot.sb_tutorial_7_signup_signin.model.User;

@Controller
public class UserController {

    @RequestMapping("/user/dashboard")
    public String getUserHome(Model model){
//    	 Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//		 String currentPrincipalName = authentication.getName();
//		 System.err.println(currentPrincipalName);
    	model.addAttribute("user", new User());
        return "user/dashboard";
    }
}
