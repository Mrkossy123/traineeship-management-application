package myy803.springboot.sb_tutorial_7_signup_signin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import myy803.springboot.sb_tutorial_7_signup_signin.model.Evaluation;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Professor;
import myy803.springboot.sb_tutorial_7_signup_signin.service.ProfessorService;

@Controller
@RequestMapping("/professor")
public class ProfessorController {
	@Autowired
	private ProfessorService professorService;
	
	@RequestMapping("/dashboard")
    public String getProfessorDashboard(){
        return "professor/dashboard";
    }
	
	@RequestMapping("/profile")
	public String retrieveProfile(Model theModel) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		theModel.addAttribute("professor", professorService.retrieveProfile(username));
		return "professor/profile";
	}
	
	@RequestMapping("/save")
	public String saveProfile(@ModelAttribute("professor") Professor professor) {
		professorService.saveProfile(professor);
		return "redirect:/professor/dashboard";
	}
	
	@RequestMapping("/listAssignedTraineeships")
	public String listAssignedTraineeships(Model theModel) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		theModel.addAttribute("professor", professorService.retrieveProfile(username));
		theModel.addAttribute("positions", professorService.retrieveAssignedPositions(username));
		return "professor/assigned-positions";
	}
	
	@RequestMapping("/evaluateAssignedTraineeship")
	public String evaluateAssignedTrainneeship(@RequestParam("positionId") int positionId, Model theModel) {
		theModel.addAttribute("positionId", positionId);
		theModel.addAttribute("evaluation", professorService.evaluateAssignedPosition(positionId));
		return "professor/evaluate-position";
	}
	
	@RequestMapping("/saveEvaluation")
	public String saveEvaluation(@RequestParam("positionId") int positionId, @ModelAttribute("evaluation") Evaluation evaluation, Model theModel) {
		professorService.saveEvaluation(positionId, evaluation);
		return "redirect:/professor/listAssignedTraineeships";
	}
}
