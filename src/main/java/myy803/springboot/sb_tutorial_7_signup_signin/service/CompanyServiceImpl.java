package myy803.springboot.sb_tutorial_7_signup_signin.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.CompanyDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipPositionDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Company;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Evaluation;
import myy803.springboot.sb_tutorial_7_signup_signin.model.EvaluationType;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;

@Service
public class CompanyServiceImpl implements CompanyService {
	@Autowired
	private CompanyDAO companyRepository;
		
	@Autowired
	private TraineeshipPositionDAO traineeshipPositionRepository;
	
	@Override
	public Company retrieveProfile(String username) {
		Optional<Company> company = companyRepository.findById(username);
		
		if(company.isPresent() == true) {
			return company.get();
		} else {
			Company comp = new Company();
			comp.setUsername(username);
			return comp;
		}
	}

	@Override
	public void saveProfile(Company company) {
		Optional<Company> theCompany = companyRepository.findById(company.getUsername());
		
		if(theCompany.isPresent() == true) {
			Company updatedCompany = theCompany.get();
			updatedCompany.setCompanyName(company.getCompanyName());;
			updatedCompany.setCompanyLocation(company.getCompanyLocation());
			
			companyRepository.save(updatedCompany);
		} else {
			companyRepository.save(company);
		}
	}

	@Override
	public List<TraineeshipPosition> retrieveAvailablePositions(String username) {
		return traineeshipPositionRepository.findByIsAssignedFalseAndCompanyUsername(username);
	}
	
	@Override
	public void addPosition(String username, TraineeshipPosition position) {
		Optional<Company> company = companyRepository.findById(username);
		
		if (company.isPresent()) {
			position.setCompany(company.get());
			position.setClosed(false);
			traineeshipPositionRepository.save(position);
		}
		else {
			throw new RuntimeException("Did not find company with username - " + username);
		}
	}
	
	@Override
	public List<TraineeshipPosition> retrieveAssignedPositions(String username) {
		return traineeshipPositionRepository.findByIsAssignedTrueAndCompanyUsername(username);
	}

	@Override
	public Evaluation evaluateAssignedPosition(int positionId) {
		Optional<TraineeshipPosition> traineeshipPosition = traineeshipPositionRepository.findById(positionId);
		
		if (traineeshipPosition.isPresent()) {
			TraineeshipPosition position = traineeshipPosition.get();
			if(position.getEvaluations() != null) {
				for(int i = 0; i < position.getEvaluations().size(); i++) {
					if(position.getEvaluations().get(i).getEvaluationType() == EvaluationType.COMPANY) {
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
					if(position.getEvaluations().get(i).getEvaluationType() == EvaluationType.COMPANY) {
						Evaluation ev = position.getEvaluations().get(i);
						ev.setEffectiveness(evaluation.getEffectiveness());
						ev.setEfficiency(evaluation.getEfficiency());
						ev.setMotivation(evaluation.getMotivation());
						
						position.getEvaluations().set(i, ev);
						traineeshipPositionRepository.save(position);
						return;
					}
				}
			}
			evaluation.setEvaluationType(EvaluationType.COMPANY);
			position.getEvaluations().add(evaluation);
			traineeshipPositionRepository.save(position);
		}
		else {
			throw new RuntimeException("Did not find traineeship position with id - " + positionId);
		}
	}
	
	@Override
	@Transactional
	public void deletePosition(int positionId) {
	    Optional<TraineeshipPosition> optionalPosition = traineeshipPositionRepository.findById(positionId);
	    
	    if (optionalPosition.isPresent()) {
	        TraineeshipPosition position = optionalPosition.get();
	        if (position.getCompany() != null) {
	            position.setCompany(null);
	        }
	        traineeshipPositionRepository.save(position);
	        traineeshipPositionRepository.delete(position);
	    } else {
	        throw new RuntimeException("Did not find traineeship position with id - " + positionId);
	    }
	}

}
