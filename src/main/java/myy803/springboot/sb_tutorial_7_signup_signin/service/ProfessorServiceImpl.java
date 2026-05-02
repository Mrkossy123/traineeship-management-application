package myy803.springboot.sb_tutorial_7_signup_signin.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.springboot.sb_tutorial_7_signup_signin.dao.ProfessorDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipPositionDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Evaluation;
import myy803.springboot.sb_tutorial_7_signup_signin.model.EvaluationType;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Professor;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;

@Service
public class ProfessorServiceImpl implements ProfessorService {
	@Autowired
	private ProfessorDAO professorRepository;
		
	@Autowired
	private TraineeshipPositionDAO traineeshipPositionRepository;
	
	
	@Override
	public Professor retrieveProfile(String username) {
		Optional<Professor> professor = professorRepository.findById(username);
		
		if(professor.isPresent() == true) {
			return professor.get();
		} else {
			Professor prof = new Professor();
			prof.setUsername(username);
			return prof;
		}
	}

	@Override
	public void saveProfile(Professor professor) {
		Optional<Professor> theProfessor = professorRepository.findById(professor.getUsername());
		
		if(theProfessor.isPresent() == true) {
			Professor updatedProfessor = theProfessor.get();
			updatedProfessor.setProfessorName(professor.getProfessorName());;
			updatedProfessor.setInterests(professor.getInterests());
			
			professorRepository.save(updatedProfessor);
		} else {
			professorRepository.save(professor);
		}
		
	}

	@Override
	public List<TraineeshipPosition> retrieveAssignedPositions(String username) {
		Optional<Professor> professor = professorRepository.findById(username);
		
		if(professor.isPresent() == true) {
			return professor.get().getSupervisedPositions();
		} else {
			return null;
		}
	}

	@Override
	public Evaluation evaluateAssignedPosition(int positionId) {
		Optional<TraineeshipPosition> traineeshipPosition = traineeshipPositionRepository.findById(positionId);
		
		if (traineeshipPosition.isPresent()) {
			TraineeshipPosition position = traineeshipPosition.get();
			
			if(position.getEvaluations() != null) {
				for(int i = 0; i < position.getEvaluations().size(); i++) {
					if(position.getEvaluations().get(i).getEvaluationType() == EvaluationType.SUPERVISOR) {
						return position.getEvaluations().get(i);
					}
				}
			}
			
			return new Evaluation();
		}
		else {
			throw new RuntimeException("Did not find traineeship position with id - " + positionId);
		}
	}

	@Override
	public void saveEvaluation(int positionId, Evaluation evaluation) {
		Optional<TraineeshipPosition> traineeshipPosition = traineeshipPositionRepository.findById(positionId);
		
		if (traineeshipPosition.isPresent()) {
			TraineeshipPosition position = traineeshipPosition.get();
			
			if(position.getEvaluations() != null) {
				for(int i = 0; i < position.getEvaluations().size(); i++) {
					if(position.getEvaluations().get(i).getEvaluationType() == EvaluationType.SUPERVISOR) {
						Evaluation ev = position.getEvaluations().get(i);
						ev.setEffectiveness(evaluation.getEffectiveness());
						ev.setEfficiency(evaluation.getEfficiency());
						ev.setMotivation(evaluation.getMotivation());
						ev.setFacilitiesProvided(evaluation.getFacilitiesProvided());
						ev.setGuidanceOfTheTrainee(evaluation.getGuidanceOfTheTrainee());
						position.getEvaluations().set(i, ev);
						traineeshipPositionRepository.save(position);
						return;
					}
				}
			}
			evaluation.setEvaluationType(EvaluationType.SUPERVISOR);
			position.getEvaluations().add(evaluation);
			traineeshipPositionRepository.save(position);
		}
		else {
			throw new RuntimeException("Did not find traineeship position with id - " + positionId);
		}
	}

}
