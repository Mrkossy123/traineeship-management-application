package myy803.springboot.sb_tutorial_7_signup_signin.service;

import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;

public interface StudentService {
	void saveProfile(Student student);
	Student retrieveProfile(String studentUsername);
	void saveLogbook(TraineeshipPosition position);
}
