package myy803.springboot.sb_tutorial_7_signup_signin.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "traineeship_positions")
public class TraineeshipPosition {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private int id;
	
	@Column(name="title")
	private String title;
	
	@Column(name="description")
	private String description;
	
	@Column(name="from_date")
	private LocalDate fromDate;
	
	@Column(name="to_date")
	private LocalDate toDate;
	
	@Column(name="topics")
	private String topics;
	
	@Column(name="skills")
	private String skills;
	
	@Column(name="isAssigned")
	private boolean isAssigned;
	
	@Column(name="student_logbook")
	private String studentLogbook;
	
	@Column(name="pass_fail_grade")
	private boolean passFailGrade;
	
	@Column(name="is_closed")
	private boolean isClosed;
	
	@OneToOne(mappedBy = "assignedTraineeship")
	private Student student;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="supervisor_username")
	private Professor supervisor;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="company_username")
	private Company company;
	
	
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name="evaluation_id")
	private List<Evaluation> evaluations;

	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public LocalDate getFromDate() {
		return fromDate;
	}


	public void setFromDate(LocalDate fromDate) {
		this.fromDate = fromDate;
	}


	public LocalDate getToDate() {
		return toDate;
	}


	public void setToDate(LocalDate toDate) {
		this.toDate = toDate;
	}


	public String getTopics() {
		return topics;
	}


	public void setTopics(String topics) {
		this.topics = topics;
	}


	public String getSkills() {
		return skills;
	}


	public void setSkills(String skills) {
		this.skills = skills;
	}


	public boolean isAssigned() {
		return isAssigned;
	}


	public void setAssigned(boolean isAssigned) {
		this.isAssigned = isAssigned;
	}


	public String getStudentLogbook() {
		return studentLogbook;
	}


	public void setStudentLogbook(String studentLogbook) {
		this.studentLogbook = studentLogbook;
	}


	public boolean isPassFailGrade() {
		return passFailGrade;
	}


	public void setPassFailGrade(boolean passFailGrade) {
		this.passFailGrade = passFailGrade;
	}


	public Student getStudent() {
		return student;
	}


	public void setStudent(Student student) {
		this.student = student;
	}


	public Professor getSupervisor() {
		return supervisor;
	}


	public void setSupervisor(Professor supervisor) {
		this.supervisor = supervisor;
	}


	public Company getCompany() {
		return company;
	}


	public void setCompany(Company company) {
		this.company = company;
	}


	public List<Evaluation> getEvaluations() {
		return evaluations;
	}


	public void setEvaluations(List<Evaluation> evaluations) {
		this.evaluations = evaluations;
	}


	public boolean isClosed() {
		return isClosed;
	}


	public void setClosed(boolean isClosed) {
		this.isClosed = isClosed;
	}
}
