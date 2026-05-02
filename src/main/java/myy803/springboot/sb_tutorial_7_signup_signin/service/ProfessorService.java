package myy803.springboot.sb_tutorial_7_signup_signin.service;

import java.util.List;

import myy803.springboot.sb_tutorial_7_signup_signin.model.Evaluation;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Professor;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;

public interface ProfessorService {
	Professor retrieveProfile(String username);
	void saveProfile(Professor professor);
	List<TraineeshipPosition> retrieveAssignedPositions(String username);
	Evaluation evaluateAssignedPosition(int positionId);
	void saveEvaluation(int positionId, Evaluation evaluation);
}
