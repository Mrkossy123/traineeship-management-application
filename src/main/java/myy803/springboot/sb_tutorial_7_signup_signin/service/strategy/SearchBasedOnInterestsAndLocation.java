package myy803.springboot.sb_tutorial_7_signup_signin.service.strategy;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;

@Component("both")
public class SearchBasedOnInterestsAndLocation implements PositionsSearchStrategy {
	@Autowired
	private SearchBasedOnInterests searchBasedOnInterests;
	
	@Autowired
	private SearchBasedOnLocation searchBasedOnLocation;
	
	@Override
	public List<TraineeshipPosition> search(String applicantUsername) {
		List<TraineeshipPosition> positionsBasedOnInterests= searchBasedOnInterests.search(applicantUsername);
		List<TraineeshipPosition> positionsBasedOnLocation= searchBasedOnLocation.search(applicantUsername);
		List<TraineeshipPosition> matchedTraineeshipPosition= new ArrayList<TraineeshipPosition>(positionsBasedOnInterests);
		for (TraineeshipPosition pos : positionsBasedOnLocation) {
		    if (!matchedTraineeshipPosition.contains(pos)) {
		    	matchedTraineeshipPosition.add(pos);
		    }
		}
		return matchedTraineeshipPosition;
	}
}
