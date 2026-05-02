package myy803.springboot.sb_tutorial_7_signup_signin.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import myy803.springboot.sb_tutorial_7_signup_signin.model.Evaluation;

@Repository
public interface EvaluationDAO extends JpaRepository<Evaluation, Integer> {
		
}
