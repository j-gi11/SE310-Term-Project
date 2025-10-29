import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

import Validators.DateValidator;
import Validators.Validator;

public class ValidDate extends Question implements Serializable {
	private static final long serialVersionUID = 1L;

	public ValidDate() {
		super();
		isGradable = true;
	}

	@Override
	public void display() {
		Output.printWithNewLine(super.getPrompt());
		Output.printWithNewLine(String.format("This question allows %d answer(s).", super.getNumOfAnswers()));

	}

	@Override
	public void edit() {
		super.askUserToChangePrompt();
		super.askUserToChangeMultipleAnswers();
	}

	@Override
	public void create() {
		super.getPromptFromUser();
		super.getMultipleAnswersFromUser();
	}

	@Override
	public QuestionResponse getResponse() {
		QuestionResponse resp = new QuestionResponse();
		String in = "";
		boolean valid = false;
		Validator validator = new DateValidator(super.getNumOfAnswers());
		display();
		Output.printWithNewLine("Separate multiple responses with commas. Enter your response in the mm/dd/yyyy "
				+ "format. (e.g. 1/1/2000, 12/31/2000)");

		while (!valid) {
			in = Input.getInput();
			valid = validator.validate(in);

			if (!valid) {
				Output.printWithoutNewLine("Enter valid input: ");
				continue;
			}
		}

		String[] split = in.split(",");
		SimpleDateFormat dateFormat = new SimpleDateFormat("M/d/yyyy");
		dateFormat.setLenient(false);

		for (String answer : split) {
			answer = answer.strip();
			Date parsedDate = null;
			try {
				parsedDate = dateFormat.parse(answer);
			} catch (ParseException e) {
				e.printStackTrace();
			}
			String formattedDate = dateFormat.format(parsedDate);
			resp.addResponse(answer);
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
			Output.printWithNewLine("" + resp);
			Output.printWithNewLine(map.get(resp) + "\n");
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
