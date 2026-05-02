package myy803.springboot.sb_tutorial_7_signup_signin.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.springboot.sb_tutorial_7_signup_signin.dao.StudentDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipPositionDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;

@Service
public class StudentServiceImpl implements StudentService {
	@Autowired
	private StudentDAO studentRepository;
	
	@Autowired
	private TraineeshipPositionDAO traineeshipPositionRepository;
	
	@Override
	public void saveProfile(Student student) {
		Optional<Student> theStudent = studentRepository.findById(student.getUsername());
		
		if(theStudent.isPresent() == true) {
			Student updatedStudent = theStudent.get();
			updatedStudent.setStudentName(student.getStudentName());
			updatedStudent.setAm(student.getAm());
			updatedStudent.setAvgGrades(student.getAvgGrades());
			updatedStudent.setPreferredLocation(student.getPreferredLocation());
			updatedStudent.setInterests(student.getInterests());
			updatedStudent.setSkills(student.getSkills());
			
			studentRepository.save(updatedStudent);
		} else {
			studentRepository.save(student);
		}
	}

	@Override
	public Student retrieveProfile(String studentUsername) {
		Optional<Student> student = studentRepository.findById(studentUsername);
		
		if(student.isPresent() == true) {
			return student.get();
		} else {
			Student stud = new Student();
			stud.setUsername(studentUsername);
			stud.setLookingForTraineeship(true);
			return stud;
		}
	}

	@Override
	public void saveLogbook(TraineeshipPosition position) {
		Optional<TraineeshipPosition> traineeshipPosition = traineeshipPositionRepository.findById(position.getId());
		
		if(traineeshipPosition.isPresent() == true) {
			TraineeshipPosition pos = traineeshipPosition.get();
			pos.setStudentLogbook(position.getStudentLogbook());
			traineeshipPositionRepository.save(pos);
		} else {
			throw new RuntimeException("Did not find traineeship position with id - " + position.getId());
		}
	}
}
