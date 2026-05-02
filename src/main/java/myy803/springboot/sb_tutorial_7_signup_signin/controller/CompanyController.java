package myy803.springboot.sb_tutorial_7_signup_signin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import myy803.springboot.sb_tutorial_7_signup_signin.model.Company;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Evaluation;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;
import myy803.springboot.sb_tutorial_7_signup_signin.service.CompanyService;

@Controller
@RequestMapping("/company")
public class CompanyController {
	@Autowired
	private CompanyService companyService;
	
	@RequestMapping("/dashboard")
    public String getCompanyDashboard(){
        return "company/dashboard";
    }
	
	@RequestMapping("/profile")
	public String retrieveProfile(Model theModel) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		theModel.addAttribute("company", companyService.retrieveProfile(username));
		return "company/profile";
	}
	
	@RequestMapping("/save")
	public String saveProfile(@ModelAttribute("company") Company company) {
		companyService.saveProfile(company);
		return "redirect:/company/dashboard";
	}
	
	@RequestMapping("/listAvailablePositions")
	public String listAvailablePositions(Model theModel) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		theModel.addAttribute("company", companyService.retrieveProfile(username));
		theModel.addAttribute("positions", companyService.retrieveAvailablePositions(username));
		return "company/available-positions";
	}
	
	@RequestMapping("/showPositionForm")
	public String showPositionForm(Model theModel) {
		theModel.addAttribute("position", new TraineeshipPosition());
		return "company/position-form";
	}
	
	@RequestMapping("/savePosition")
	public String savePosition(Model theModel, @ModelAttribute("position") TraineeshipPosition position) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		companyService.addPosition(username, position);
		return "redirect:/company/listAvailablePositions";
	}
	
	@RequestMapping("/listAssignedPositions")
	public String listAssignedPositions(Model theModel) {
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		theModel.addAttribute("company", companyService.retrieveProfile(username));
		theModel.addAttribute("positions", companyService.retrieveAssignedPositions(username));
		return "company/assigned-positions";
	}
	
	@RequestMapping("/evaluateAssignedTraineeship")
	public String evaluateAssignedTrainneeship(@RequestParam("positionId") int positionId, Model theModel) {
		theModel.addAttribute("positionId", positionId);
		theModel.addAttribute("evaluation", companyService.evaluateAssignedPosition(positionId));
		return "company/evaluate-position";
	}
	
	@RequestMapping("/saveEvaluation")
	public String saveEvaluation(@RequestParam("positionId") int positionId, @ModelAttribute("evaluation") Evaluation evaluation, Model theModel) {
		companyService.saveEvaluation(positionId, evaluation);
		return "redirect:/company/listAssignedPositions";
	}
	
	@RequestMapping("/deletePosition")
	public String deletePosition(@RequestParam("positionId") int positionId) {
		companyService.deletePosition(positionId);
		return "redirect:/company/listAvailablePositions";
	}
}
