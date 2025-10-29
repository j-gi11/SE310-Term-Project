import java.io.Serializable;
import java.util.ArrayList;

public class Survey implements Serializable {
	private static final long serialVersionUID = 1L;
	private String name;
	private ArrayList<Question> questions;
	private ArrayList<SurveyResponse> responses;
	private int currentNumberOfResponses;

	public Survey(String name) {
		this.name = name;
		questions = new ArrayList<Question>();
		responses = new ArrayList<SurveyResponse>();
		currentNumberOfResponses = 0;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void addQuestion(Question question) {
		questions.add(question);
	}

	public void addResponse(SurveyResponse response) {
		responses.add(response);
	}

	public ArrayList<Question> getQuestions() {
		return questions;
	}

	public ArrayList<SurveyResponse> getResponses() {
		return responses;
	}

	public void display() {
		int i = 1;
		for (Question q : questions) {
			Output.printWithoutNewLine(i + ") ");
			q.display();
			Output.printWithNewLine("");
			i++;
		}
	}

	public void tabulate() {
		int i = 1;
		for (Question q : questions) {
			Output.printWithoutNewLine(i + ") ");
			q.display();
			displayTabulatedAnswer(q, i - 1);
			Output.printWithoutNewLine("\n");
			i++;
		}
	}

	private void displayTabulatedAnswer(Question q, int index) {
		ArrayList<QuestionResponse> qResponses = new ArrayList<QuestionResponse>();
		for (SurveyResponse r : responses) {
			QuestionResponse qr = r.getSingleQuestionResponse(index);
			qResponses.add(qr);
		}
		q.tabulate(qResponses);
	}

}
