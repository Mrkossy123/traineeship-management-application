package myy803.springboot.sb_tutorial_7_signup_signin.service;

import java.util.List;

import myy803.springboot.sb_tutorial_7_signup_signin.model.Company;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Evaluation;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;

public interface CompanyService {
	Company retrieveProfile(String username);
	void saveProfile(Company company);
	List<TraineeshipPosition> retrieveAvailablePositions(String username);
	void addPosition(String username, TraineeshipPosition position);
	List<TraineeshipPosition> retrieveAssignedPositions(String username);
	Evaluation evaluateAssignedPosition(int positionId);
	void saveEvaluation(int positionId, Evaluation evaluation);
	void deletePosition(int positionId);
}
