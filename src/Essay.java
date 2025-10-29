import java.io.Serializable;
import java.util.ArrayList;

public class Essay extends Question implements Serializable {
	private static final long serialVersionUID = 1L;

	public Essay() {
		super();
		isGradable = false;
	}

	public Essay(String prompt, boolean multipleAnswers) {
		super(prompt, multipleAnswers);
	}

	@Override
	public void display() {
		Output.printWithNewLine(super.getPrompt());
		if (super.hasMultipleAnswers()) {
			Output.printWithNewLine(String.format("This question allows %s answers.", super.getNumOfAnswers()));
		} else {
			Output.printWithNewLine("This question allows only one answer.");
		}
	}

	@Override
	public void create() {
		super.getPromptFromUser();
		super.getMultipleAnswersFromUser();

	}

	@Override
	public void edit() {
		this.display();

		super.askUserToChangePrompt();
		super.askUserToChangeMultipleAnswers();

	}

	@Override
	public QuestionResponse getResponse() {
		display();
		QuestionResponse resp = new QuestionResponse();
		int numOfResponses;

		if (super.hasMultipleAnswers()) {
			numOfResponses = super.getNumOfAnswers();
		} else {
			numOfResponses = 1;
		}

		Output.printWithNewLine("Separate answers by line (clicking enter).");
		while (numOfResponses > 0) {
			String in = Input.getInput();
			resp.addResponse(in);

			numOfResponses--;
		}
		return resp;
	}

	@Override
	public void tabulate(ArrayList<QuestionResponse> responses) {
		for (QuestionResponse qr : responses) {
			qr.display();
		}
		Output.printWithNewLine("");
	}

	@Override
	public boolean isCorrectAnswer(QuestionResponse correctAnswer, QuestionResponse responseAnswer) {
		// doesnt matter
		return false;
	}
}
