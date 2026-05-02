package myy803.springboot.sb_tutorial_7_signup_signin.service.strategy;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import myy803.springboot.sb_tutorial_7_signup_signin.dao.StudentDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipPositionDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;

@Component("interests")
public class SearchBasedOnInterests implements PositionsSearchStrategy {
	@Autowired
	private StudentDAO studentRepository;
	
	@Autowired
	private TraineeshipPositionDAO traineeshipPositionRepository;
	 

	@Override
	public List<TraineeshipPosition> search(String applicantUsername) {
		Student student = studentRepository.findById(applicantUsername).get();
		List<TraineeshipPosition> matchedTraineeshipPosition= new ArrayList<TraineeshipPosition>();
		List<TraineeshipPosition> availablePositions=traineeshipPositionRepository.findByIsAssignedFalse();
		String[] studentInterests =student.getInterests().split(",");
		
		for(int i=0; i <availablePositions.size(); i++) {
			String[] positionTopics=availablePositions.get(i).getTopics().split(",");
				
			if(jaccardSimilarityMetric(studentInterests, positionTopics) >= 0.5 && hasRequiredSkills(studentInterests, positionTopics)) {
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
	
	private double jaccardSimilarityMetric(String[] studentInterests, String[] positionTopics) {
		int countSame = 0;

		for (String interest : studentInterests) {
	        for (String topic : positionTopics) {
	            if (interest.equalsIgnoreCase(topic)) {
	            	countSame++;
	            }
	        }
	    }
	    
	    int countUnique = studentInterests.length+ positionTopics.length-countSame;
	    return (double) countSame/countUnique;
    }
}
