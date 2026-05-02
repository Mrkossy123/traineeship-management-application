package myy803.springboot.sb_tutorial_7_signup_signin.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import myy803.springboot.sb_tutorial_7_signup_signin.model.Company;
import myy803.springboot.sb_tutorial_7_signup_signin.model.TraineeshipPosition;

@Repository
public interface CompanyDAO extends JpaRepository<Company, String> {
	public List<TraineeshipPosition> findByPositionsIsAssignedIsFalse();
}
