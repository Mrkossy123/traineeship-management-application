package myy803.springboot.sb_tutorial_7_signup_signin.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student {
	@Id
	@Column(name="username")
	private String username;
	
	@Column(name="student_name")
	private String studentName;
	
	@Column(name="am")
	private String am;
	
	@Column(name="avg_grades")
	private double avgGrades;
	
	@Column(name="preferred_location")
	private String preferredLocation;
	
	@Column(name="interests")
	private String interests;
	
	@Column(name="skills")
	private String skills;
	
	@Column(name="looking_for_traineeship")
	private boolean lookingForTraineeship;
	
	@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name="Traineeship_id")
	private TraineeshipPosition assignedTraineeship;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getAm() {
		return am;
	}

	public void setAm(String am) {
		this.am = am;
	}

	public double getAvgGrades() {
		return avgGrades;
	}

	public void setAvgGrades(double avgGrades) {
		this.avgGrades = avgGrades;
	}

	public String getPreferredLocation() {
		return preferredLocation;
	}

	public void setPreferredLocation(String preferredLocation) {
		this.preferredLocation = preferredLocation;
	}

	public String getInterests() {
		return interests;
	}

	public void setInterests(String interests) {
		this.interests = interests;
	}

	public String getSkills() {
		return skills;
	}

	public void setSkills(String skills) {
		this.skills = skills;
	}

	public boolean isLookingForTraineeship() {
		return lookingForTraineeship;
	}

	public void setLookingForTraineeship(boolean lookingForTraineeship) {
		this.lookingForTraineeship = lookingForTraineeship;
	}

	public TraineeshipPosition getAssignedTraineeship() {
		return assignedTraineeship;
	}

	public void setAssignedTraineeship(TraineeshipPosition assignedTraineeship) {
		this.assignedTraineeship = assignedTraineeship;
	}
}
