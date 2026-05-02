package myy803.springboot.sb_tutorial_7_signup_signin.service.strategy;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import myy803.springboot.sb_tutorial_7_signup_signin.dao.ProfessorDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipPositionDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Professor;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;

@Component("load")
public class AssignmentBasedOnLoad implements SupervisorAssignmentStrategy {
	@Autowired
	private TraineeshipPositionDAO traineeshipPositionRepository;
	
	@Autowired
	private ProfessorDAO professorRepository;
	
	@Override
	public void assign(int positionId) {
		Professor bestProfessor = null;
		int minPositions = 9999999;
		List<Professor> availableProfessors = professorRepository.findAll();
		for(int i = 0; i < availableProfessors.size(); i++) {
			int supervising = 0;
			for(int j = 0; j < availableProfessors.get(i).getSupervisedPositions().size(); j++) {
				if(availableProfessors.get(i).getSupervisedPositions().get(j).isClosed() == false) {
					supervising++;
				}
			}
			if(supervising < minPositions) {
				minPositions = supervising;
				bestProfessor = availableProfessors.get(i);
			}
		}
		
		if(bestProfessor != null) {
			TraineeshipPosition traineeshipPosition = traineeshipPositionRepository.findById(positionId).get();
			traineeshipPosition.setSupervisor(bestProfessor);
			traineeshipPositionRepository.save(traineeshipPosition);
		}
	}

}
