package myy803.springboot.sb_tutorial_7_signup_signin.service.strategy;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import myy803.springboot.sb_tutorial_7_signup_signin.dao.CompanyDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.StudentDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;

@Component("location")
public class SearchBasedOnLocation implements PositionsSearchStrategy {
	@Autowired
	private StudentDAO studentRepository;
	
	@Autowired
	private CompanyDAO companyRepository;
	
	@Override
	public List<TraineeshipPosition> search(String applicantUsername) {
		Student student = studentRepository.findById(applicantUsername).get();
		List<TraineeshipPosition> matchedTraineeshipPosition = new ArrayList<TraineeshipPosition>();
		List<TraineeshipPosition> availablePositions=companyRepository.findByPositionsIsAssignedIsFalse();
		String[] studentInterests =student.getInterests().split(",");
		
		for(int i=0; i <availablePositions.size(); i++) {
			String[] positionTopics=availablePositions.get(i).getTopics().split(",");
			if(availablePositions.get(i).getCompany().getCompanyLocation().equalsIgnoreCase(student.getPreferredLocation()) && hasRequiredSkills(studentInterests,positionTopics)) {
				matchedTraineeshipPosition.add(availablePositions.get(i));
			}
		}
		
		return matchedTraineeshipPosition;
	}
	
	private boolean hasRequiredSkills(String[] studentInterests, String[] positionTopics) {
		for (String topic : positionTopics) {
			boolean found=false;
	        for (String studentInterest : studentInterests) {
	            if (topic.equalsIgnoreCase(studentInterest)) {
	            	found = true;
	            }
	        }
	        if (found == false) {
	        	return false;
	        }
	    }
		
		return true;
	}

}
