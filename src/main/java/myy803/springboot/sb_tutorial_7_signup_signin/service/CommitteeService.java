package myy803.springboot.sb_tutorial_7_signup_signin.service;

import java.util.List;

import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;

public interface CommitteeService {
	List<TraineeshipPosition> retrievePositionsForApplicant(String applicantUsername, String strategy);
	List<Student> retrieveTraineeshipApplications();
	void assignPosition(int positionId, String studentUsername);
	void assignSupervisor(int positionId, String strategy);
	List<TraineeshipPosition> listAssignedTraineeships();
	void completeAssignedTraineeships(int positionId, String finalResult);
	TraineeshipPosition retreivePosition(int positionId);
}
