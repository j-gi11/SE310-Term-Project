import java.io.Serializable;
import java.util.ArrayList;

import Validators.MultipleChoiceValidator;
import Validators.Validator;

public class TrueFalse extends MultipleChoice implements Serializable {
	private static final long serialVersionUID = 1L;

	public TrueFalse() {
		super();
		isGradable = true;
	}

	@Override
	public void display() {
		super.display();
	}

	@Override
	public void edit() {
		super.askUserToChangePrompt();
	}

	@Override
	public void create() {
		super.getPromptFromUser();

		super.getChoices().add("True");
		super.getChoices().add("False");
		super.setMultipleAnswers(false);
		super.setNumOfAnswers(1);
	}

	@Override
	public QuestionResponse getResponse() {
		QuestionResponse resp = new QuestionResponse();
		String in = "";
		boolean valid = false;
		Validator validator = new MultipleChoiceValidator(choices, super.getNumOfAnswers(), "answer");

		display();

		while (!valid) {
			in = Input.getInput();
			valid = validator.validate(in);

			if (!valid) {
				Output.printWithoutNewLine("Please enter a valid input: ");
				continue;
			}

			String[] split = in.split(",");
			for (String answer : split) {
				answer = answer.strip();
				int index = answer.toLowerCase().charAt(0) - 'a';
				resp.addResponse(choices.get(index));
			}

		}

		return resp;
	}

	@Override
	public void tabulate(ArrayList<QuestionResponse> responses) {
		int numOfTrue = 0;
		int numOfFalse = 0;
		for (QuestionResponse qr : responses) {
			String resp = qr.getSingleResponse(0);
			if (resp.equals("True")) {
				numOfTrue++;
			} else {
				numOfFalse++;
			}
		}

		Output.printWithNewLine("True: " + numOfTrue);
		Output.printWithNewLine("False: " + numOfFalse);
	}
}
