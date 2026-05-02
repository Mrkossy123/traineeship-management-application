package myy803.springboot.sb_tutorial_7_signup_signin.service.strategy;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import myy803.springboot.sb_tutorial_7_signup_signin.dao.ProfessorDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.dao.TraineeshipPositionDAO;
import myy803.springboot.sb_tutorial_7_signup_signin.model.Professor;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;

@Component("interests_professor")
public class AssignmentBasedOnInterests implements SupervisorAssignmentStrategy {
	@Autowired
	private TraineeshipPositionDAO traineeshipPositionRepository;
	
	@Autowired
	private ProfessorDAO professorRepository;	 

	@Override
	public void assign(int positionId) {
		TraineeshipPosition traineeshipPosition = traineeshipPositionRepository.findById(positionId).get();
		Professor bestProfessor = null;
        double highestSimilarity = 0;

        String[] positionTopics = traineeshipPosition.getTopics().split(",");
        System.out.println(positionTopics[0]);
        List<Professor> allProfessors = professorRepository.findAll();
        
        for (int i = 0; i < allProfessors.size(); i++) {
            String[] professorInterests = allProfessors.get(i).getInterests().split(",");

            double similarity = jaccardSimilarityMetric(professorInterests, positionTopics);
            if (similarity >= 0.5 && similarity > highestSimilarity) {
                highestSimilarity = similarity;
                bestProfessor = allProfessors.get(i);
            }
        }
        if(bestProfessor!= null) {
			traineeshipPosition.setSupervisor(bestProfessor);
			traineeshipPositionRepository.save(traineeshipPosition);
		}
	}
	
	private double jaccardSimilarityMetric(String[] professorInterests, String[] positionTopics) {
		int countSame = 0;

		for (String interest : professorInterests) {
			System.out.println(interest);
	        for (String topic : positionTopics) {
	            if (interest.equalsIgnoreCase(topic)) {
	            	countSame++;
	            }
	        }
	    }
	    
	    int countUnique = professorInterests.length+ positionTopics.length-countSame;
	    return (double) countSame/countUnique;
    }
}
