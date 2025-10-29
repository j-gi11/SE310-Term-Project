import java.io.Serializable;

public class TestResponse extends SurveyResponse implements Serializable {
	private static final long serialVersionUID = 1L;
	private Integer grade;

	public TestResponse() {
		super();
		grade = null;
	}

	public Integer getGrade() {
		return grade;
	}

	public void setGrade(Integer grade) {
		this.grade = grade;
	}

	public void grade() {
		return;
	}

	public void printGrade() {
		return;
	}
}
