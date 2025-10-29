import java.io.Serializable;
import java.util.ArrayList;

public class SurveyResponse implements Serializable {
	private static final long serialVersionUID = 1L;
	private ArrayList<QuestionResponse> questionResponses;

	public SurveyResponse() {
		questionResponses = new ArrayList<QuestionResponse>();
	}

	public void addQuestionResponse(QuestionResponse qResponse) {
		questionResponses.add(qResponse);
	}

	public QuestionResponse getSingleQuestionResponse(int index) {
		if (index >= 0 && index < questionResponses.size()) {
			return questionResponses.get(index);
		} else {
			System.out.println("cant get question response, index out of bounds");
			return null;
		}
	}

	public ArrayList<QuestionResponse> getQuestionResponses() {
		return questionResponses;
	}

	public void setSingleQuestionResponse(QuestionResponse qr, int index) {
		if (index > 0 || index < questionResponses.size()) {
			questionResponses.set(index, qr);
		} else {
			Output.printWithNewLine("Cant set question response, index out of bounds");
		}
	}
}
