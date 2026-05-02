package myy803.springboot.sb_tutorial_7_signup_signin.service.strategy;

import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class SupervisorAssigmentFactory {
	private final Map<String, SupervisorAssignmentStrategy> strategies;

    public SupervisorAssigmentFactory(Map<String, SupervisorAssignmentStrategy> strategies) {
        this.strategies = strategies;
    }

    public SupervisorAssignmentStrategy create(String strategy) {
    	SupervisorAssignmentStrategy searchStrategy = strategies.get(strategy);
        if (searchStrategy == null) {
            throw new IllegalArgumentException("Invalid strategy: " + strategy);
        }
        return searchStrategy;
    }
}
