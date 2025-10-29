import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

import Validators.IntegerWithinRangeValidator;
import Validators.ShortAnswerValidator;
import Validators.Validator;
import Validators.YesOrNoValidator;

public class ShortAnswer extends Essay implements Serializable {
	private static final long serialVersionUID = 1L;
	private int maxWords;

	public ShortAnswer() {
		super();
		isGradable = true;
	}

	public int getMaxWords() {
		return maxWords;
	}

	public void setMaxWords(int maxWords) {
		this.maxWords = maxWords;
	}

	private void getMaxWordsFromUser() {
		boolean valid = false;
		String in = "";
		Validator validator = new IntegerWithinRangeValidator(1, Integer.MAX_VALUE);

		Output.printWithoutNewLine("Enter the maximum number of words this question should have: ");

		while (!valid) {
			in = Input.getInput();
			valid = validator.validate(in);

			if (!valid) {
				Output.printWithoutNewLine("Please enter a valid positive integer: ");
			}

		}

		maxWords = Integer.parseInt(in);
	}

	@Override
	public void create() {
		super.create();
		this.getMaxWordsFromUser();

	}

	@Override
	public void display() {
		super.display();
		Output.printWithNewLine(String.format("This question has a maximum words count of %d.", maxWords));
	}

	@Override
	public void edit() {
		super.edit();

		boolean valid = false;
		String in = "";
		Validator validator = new YesOrNoValidator();
		Output.printWithoutNewLine("Would you like to change the maximum number of words? (y/n): ");

		while (!valid) {
			in = Input.getInput();
			valid = validator.validate(in);

			if (!valid) {
				Output.printWithoutNewLine("Please enter valid input (y/n): ");
			}

			if (in.equalsIgnoreCase("y")) {
				getMaxWordsFromUser();
			}
		}
	}

	@Override
	public QuestionResponse getResponse() {
		display();
		QuestionResponse resp = new QuestionResponse();
		int numOfResponses;
		Validator validator = new ShortAnswerValidator(maxWords);

		if (super.hasMultipleAnswers()) {
			numOfResponses = super.getNumOfAnswers();
		} else {
			numOfResponses = 1;
		}

		Output.printWithNewLine(String.format("The max number of words is inclusive of all your answers. So the %d "
				+ "response(s) this question allows can have %d words in total", numOfResponses, maxWords));
		Output.printWithNewLine("Separate answers by line (clicking enter).");
		while (numOfResponses > 0) {
			String in = Input.getInput();
			resp.addResponse(in);

			numOfResponses--;
		}

		if (!validator.validate(String.join(" ", resp.getResponses()))) {
			Output.printWithNewLine(
					"You exceeded the number of words allowed for this question. You will have to " + "re-answer.");
			resp = getResponse();
		}

		return resp;
	}

	@Override
	public void tabulate(ArrayList<QuestionResponse> responses) {
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		for (QuestionResponse qr : responses) {
			for (String resp : qr.getResponses()) {
				if (map.containsKey(resp)) {
					map.put(resp, map.get(resp) + 1);
				} else {
					map.put(resp, 1);
				}
			}
		}
		for (String resp : map.keySet()) {
			Output.printWithNewLine("" + resp + " " + map.get(resp));
		}
	}

	@Override
	public boolean isCorrectAnswer(QuestionResponse correctAnswer, QuestionResponse responseAnswer) {
		for (String response : responseAnswer.getResponses()) {
			if (!correctAnswer.getResponses().contains(response)) {
				return false;
			}
		}
		return true;
	}
}
