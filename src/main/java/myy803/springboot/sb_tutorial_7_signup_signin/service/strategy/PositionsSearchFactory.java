package myy803.springboot.sb_tutorial_7_signup_signin.service.strategy;

import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class PositionsSearchFactory {

    private final Map<String, PositionsSearchStrategy> strategies;

    public PositionsSearchFactory(Map<String, PositionsSearchStrategy> strategies) {
        this.strategies = strategies;
    }

    public PositionsSearchStrategy create(String strategy) {
        PositionsSearchStrategy searchStrategy = strategies.get(strategy);
        if (searchStrategy == null) {
            throw new IllegalArgumentException("Invalid strategy: " + strategy);
        }
        return searchStrategy;
    }
}
