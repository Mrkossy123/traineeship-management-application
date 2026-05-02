package myy803.springboot.sb_tutorial_7_signup_signin.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.springboot.sb_tutorial_7_signup_signin.dao.StudentDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipPositionDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;
import myy803.springboot.sb_tutorial_7_signup_signin.service.strategy.PositionsSearchFactory;
import myy803.springboot.sb_tutorial_7_signup_signin.service.strategy.PositionsSearchStrategy;
import myy803.springboot.sb_tutorial_7_signup_signin.service.strategy.SupervisorAssigmentFactory;
import myy803.springboot.sb_tutorial_7_signup_signin.service.strategy.SupervisorAssignmentStrategy;

@Service
public class CommitteeServiceImpl implements CommitteeService {
	@Autowired
	private PositionsSearchFactory positionsSearchFactory;
	
	@Autowired
	private SupervisorAssigmentFactory supervisorAssigmentFactory;
	
	@Autowired
	private StudentDAO studentRepository;
	
	@Autowired
	private TraineeshipPositionDAO traineeshipPositionRepository;
	
	@Override
	public List<TraineeshipPosition> retrievePositionsForApplicant(String applicantUsername, String strategy) {
		PositionsSearchStrategy stra = positionsSearchFactory.create(strategy);
		return stra.search(applicantUsername);
	}

	@Override
	public List<Student> retrieveTraineeshipApplications() {
		return studentRepository.findByLookingForTraineeshipTrue();
	}

	@Override
	public void assignPosition(int positionId, String studentUsername) {
		Optional<Student> student = studentRepository.findById(studentUsername);
		
		if(student.isPresent() == true) {
			Student stud = student.get();
			Optional<TraineeshipPosition> position = traineeshipPositionRepository.findById(positionId);
			
			if(position.isPresent() == true) {
				TraineeshipPosition pos = position.get();
				pos.setAssigned(true);
				stud.setAssignedTraineeship(pos);
				stud.setLookingForTraineeship(false);
				
				studentRepository.save(stud);
			} else {
				throw new RuntimeException("Did not find traineeship position with id - " + positionId);
			}
		} else {
			throw new RuntimeException("Did not find student with username - " + studentUsername);
		}
	}
	
	@Override
	public List<TraineeshipPosition> listAssignedTraineeships() {
		return traineeshipPositionRepository.findByIsAssignedTrue();
	}
	
	@Override
	public void assignSupervisor(int positionId, String strategy) {
		SupervisorAssignmentStrategy stra = supervisorAssigmentFactory.create(strategy);
		stra.assign(positionId);
	}
	
	@Override
	public TraineeshipPosition retreivePosition(int positionId) {
		Optional<TraineeshipPosition> position = traineeshipPositionRepository.findById(positionId);
		
		if(position.isPresent() == true) {
			return position.get();
		} else {
			throw new RuntimeException("Did not find traineeship position with id - " + positionId);
		}
	}
	
	@Override
	public void completeAssignedTraineeships(int positionId, String finalResult) {
		Optional<TraineeshipPosition> position = traineeshipPositionRepository.findById(positionId);
		if(position.isPresent() == true) {
			TraineeshipPosition pos = position.get();
			pos.setClosed(true);
			if(finalResult.equals("Pass")) {
				pos.setPassFailGrade(true);
			}else {
				pos.setPassFailGrade(false);
			}
			traineeshipPositionRepository.save(pos);
			
		} else {
			throw new RuntimeException("Did not find traineeship position with id - " + positionId);
		}
	}

}
