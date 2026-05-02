package myy803.springboot.sb_tutorial_7_signup_signin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import myy803.springboot.sb_tutorial_7_signup_signin.model.Evaluation;
import myy803.springboot.sb_tutorial_7_signup_signin.model.EvaluationType;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;
import myy803.springboot.sb_tutorial_7_signup_signin.service.CommitteeService;

@Controller
@RequestMapping("/committee")
public class CommitteeController {
	@Autowired
	private CommitteeService committeeService;
	
	@RequestMapping("/dashboard")
    public String getCommitteeDashboard(){
        return "committee/dashboard";
    }
	
	@RequestMapping("/listTraineeshipApplications")
    public String listTraineeshipApplications(Model theModel){
		theModel.addAttribute("students", committeeService.retrieveTraineeshipApplications());
        return "committee/applicants";
    }
	
	@RequestMapping("/findPositions")
    public String findPositions(@RequestParam("studentUsername") String studentUsername, @RequestParam("strategy") String strategy, Model theModel){
		theModel.addAttribute("traineeshipApplications", committeeService.retrievePositionsForApplicant(studentUsername, strategy));
		theModel.addAttribute("studentUsername", studentUsername);
        return "committee/traineeship-applications";
    }
	
	@RequestMapping("/assignPosition")
    public String assignPosition(@RequestParam("positionId") int positionId, @RequestParam("studentUsername") String studentUsername, Model theModel){
		committeeService.assignPosition(positionId, studentUsername);
		return "redirect:/committee/dashboard";
    }
	
	@RequestMapping("/assignSupervisor")
    public String assignSupervisor(@RequestParam("positionId") int positionId, @RequestParam("strategy") String strategy, Model theModel){
		committeeService.assignSupervisor(positionId, strategy);
        return "redirect:/committee/listAssignedTraineeships";
    }
	
	@RequestMapping("/listAssignedTraineeships")
    public String listAssignedTraineeships(Model theModel){
		theModel.addAttribute("traineeshipApplications", committeeService.listAssignedTraineeships());
        return "committee/assigned-traineeships";
    }
	
	@RequestMapping("/showEvaluations")
    public String showEvaluations(@RequestParam("positionId") int positionId, Model theModel){
		TraineeshipPosition position = committeeService.retreivePosition(positionId);
		Evaluation professorEvaluation = null;
		Evaluation companyEvaluation = null;
		
		for(Evaluation ev:position.getEvaluations()) {
			if(ev.getEvaluationType() == EvaluationType.SUPERVISOR) {
				professorEvaluation=ev;
			}
			if(ev.getEvaluationType() == EvaluationType.COMPANY) {
				companyEvaluation=ev;
			}
		}
		theModel.addAttribute("professorEvaluation", professorEvaluation);
		theModel.addAttribute("companyEvaluation", companyEvaluation);
		theModel.addAttribute("positionId", position.getId());
        return "committee/evaluations";
    }
	
	@RequestMapping("/completeAssignedTraineeships")
    public String completeAssignedTraineeships(@RequestParam("positionId") int positionId, @RequestParam("finalResult") String finalResult, Model theModel){
		committeeService.completeAssignedTraineeships(positionId, finalResult);
        return "redirect:/committee/listAssignedTraineeships";
    }
}
