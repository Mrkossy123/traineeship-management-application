package myy803.springboot.sb_tutorial_7_signup_signin.model;

public enum EvaluationType {
	COMPANY("Company"),
	SUPERVISOR("Supervisor");

    private final String value;

    private EvaluationType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
