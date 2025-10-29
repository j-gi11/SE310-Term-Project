import java.io.Serializable;

import Validators.Validator;
import Validators.YesOrNoValidator;

public class Test extends Survey implements Serializable {
	private static final long serialVersionUID = 1L;
	private TestResponse correctAnswers;

	public Test(String name) {
		super(name);
		correctAnswers = new TestResponse();
	}

	public SurveyResponse getCorrectAnswers() {
		return correctAnswers;
	}

	public void setCorrectAnswers(TestResponse correctAnswers) {
		this.correctAnswers = correctAnswers;
	}

	public void addCorrectAnswer(QuestionResponse qr) {
		correctAnswers.addQuestionResponse(qr);
	}

	public void displayWithCorrectAnswers() {
		int i = 1;
		for (Question q : super.getQuestions()) {
			Output.printWithoutNewLine(i + ") ");
			q.display();
			QuestionResponse correctAnswer = correctAnswers.getSingleQuestionResponse(i - 1);
			Output.printWithNewLine("Correct Answer(s):");
			if (correctAnswer == null) {
				Output.printWithNewLine("No Correct Answer");
			} else {
				for (String answer : correctAnswer.getResponses()) {
					Output.printWithNewLine(answer);
				}
			}
			Output.printWithNewLine("");
			i++;
		}
	}

	public void userChangeCorrectAnswer(Question q, int index) {
		boolean valid = false;
		String in = "";
		Validator validator = new YesOrNoValidator();

		Output.printWithNewLine("Current correct answer(s) is:");
		QuestionResponse correct = correctAnswers.getSingleQuestionResponse(index);
		for (String response : correct.getResponses()) {
			Output.printWithNewLine(response);
		}
		Output.printWithoutNewLine("Do you wish to change the correct answer? (y/n): ");

		while (!valid) {
			in = Input.getInput();
			valid = validator.validate(in);

			if (!valid) {
				Output.printWithoutNewLine("Please enter a valid input (y/n): ");
			}
		}

		if (in.equalsIgnoreCase("y")) {
			QuestionResponse correctAnswer = q.getResponse();
			correctAnswers.setSingleQuestionResponse(correctAnswer, index);
		}

	}
}
