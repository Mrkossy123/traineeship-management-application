package myy803.springboot.sb_tutorial_7_signup_signin.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "evaluations")
public class Evaluation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private int id;
	
	@Enumerated(EnumType.STRING)
    @Column(name="evaluation_type", length = 50)
	private EvaluationType evaluationType;
	
	@Column(name="motivation")
	private int motivation;
	
	@Column(name="efficiency")
	private int efficiency;
	
	@Column(name="effectiveness")
	private int effectiveness;
	
	@Column(name="facilities_provided")
	private Integer facilitiesProvided;
	
	@Column(name="guidance_of_the_trainee")
	private Integer guidanceOfTheTrainee;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public EvaluationType getEvaluationType() {
		return evaluationType;
	}

	public void setEvaluationType(EvaluationType evaluationType) {
		this.evaluationType = evaluationType;
	}

	public int getMotivation() {
		return motivation;
	}

	public void setMotivation(int motivation) {
		this.motivation = motivation;
	}

	public int getEfficiency() {
		return efficiency;
	}

	public void setEfficiency(int efficiency) {
		this.efficiency = efficiency;
	}

	public int getEffectiveness() {
		return effectiveness;
	}

	public void setEffectiveness(int effectiveness) {
		this.effectiveness = effectiveness;
	}

	public Integer getFacilitiesProvided() {
		return facilitiesProvided;
	}

	public void setFacilitiesProvided(Integer facilitiesProvided) {
		this.facilitiesProvided = facilitiesProvided;
	}

	public Integer getGuidanceOfTheTrainee() {
		return guidanceOfTheTrainee;
	}

	public void setGuidanceOfTheTrainee(Integer guidanceOfTheTrainee) {
		this.guidanceOfTheTrainee = guidanceOfTheTrainee;
	}
}
