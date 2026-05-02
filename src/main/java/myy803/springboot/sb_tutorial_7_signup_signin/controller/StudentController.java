package myy803.springboot.sb_tutorial_7_signup_signin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;
import myy803.springboot.sb_tutorial_7_signup_signin.service.StudentService;

@Controller
@RequestMapping("/student")
public class StudentController {
	@Autowired
	private StudentService studentService;
	
	@RequestMapping("/dashboard")
    public String getStudentDashboard(){
        return "student/dashboard";
    }
	
	@RequestMapping("/profile")
	public String retrieveProfile(Model theModel) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		theModel.addAttribute("student", studentService.retrieveProfile(username));
		return "student/profile";
	}
	
	@RequestMapping("/save")
	public String saveProfile(@ModelAttribute("student") Student student) {
		studentService.saveProfile(student);
		return "redirect:/student/dashboard";
	}
	
	@RequestMapping("/fillLogbook")
	public String fillLogbook(Model theModel) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		Student student = studentService.retrieveProfile(username);
		theModel.addAttribute("position", student.getAssignedTraineeship());
		return "student/logbook";
	}
	
	@RequestMapping("/saveLogbook")
	public String saveLogbook(@ModelAttribute("position") TraineeshipPosition position) {
		studentService.saveLogbook(position);
		return "redirect:/student/dashboard";
	}
}
