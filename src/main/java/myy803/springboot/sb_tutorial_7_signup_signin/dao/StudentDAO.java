package myy803.springboot.sb_tutorial_7_signup_signin.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import myy803.springboot.sb_tutorial_7_signup_signin.model.Student;

@Repository
public interface StudentDAO extends JpaRepository<Student, String> {
	List<Student> findByLookingForTraineeshipTrue();
}
