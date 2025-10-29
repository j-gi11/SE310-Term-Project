import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

import Validators.MultipleChoiceValidator;
import Validators.Validator;

public class MultipleChoice extends Question implements Serializable {
	private static final long serialVersionUID = 1L;
	ArrayList<String> choices;

	public MultipleChoice() {
		choices = new ArrayList<String>();
		isGradable = true;
	}

	public void addChoice(String choice) {
		choices.add(choice);
	}

	public void removeChoice(int index) {
		choices.remove(index);
	}

	public ArrayList<String> getChoices() {
		return choices;
	}

	private void userAddChoices() {
		displayChoices();
		String in = "";

		while (!in.equalsIgnoreCase("q")) {
			Output.printWithoutNewLine("Enter new choice (q to quit): ");
			in = Input.getInput();

			if (!in.equalsIgnoreCase("q")) {
				choices.add(in);
			}
		}

	}

	private void userDeleteChoices() {

		String in = "";

		while (!in.equalsIgnoreCase("q")) {
			if (choices.size() == 0) {
				Output.printWithNewLine("No choices to delete. Add some choices");
				return;
			}

			displayChoices();
			Output.printWithoutNewLine("Please enter the choice you wish to remove (q to return)" + ": ");

			in = Input.getInput();
			if (!in.equalsIgnoreCase("q")) {
				Validator validator = new MultipleChoiceValidator(choices, super.getNumOfAnswers(), "single");

				if (validator.validate(in)) {
					removeChoice(in.toLowerCase().charAt(0) - 'a');
				} else {
					Output.printWithNewLine("Please enter valid input.");
				}

			}

		}
	}

	private void userEditChoices() {
		if (choices.size() == 0) {
			Output.printWithNewLine("No choices to edit. Add some choices");
			return;
		}

		String in = "";

		while (!in.equalsIgnoreCase("q")) {
			displayChoices();
			Output.printWithoutNewLine("Please enter the choice you wish to edit (q to return)" + ": ");

			in = Input.getInput();
			if (!in.equalsIgnoreCase("q")) {
				Validator validator = new MultipleChoiceValidator(choices, super.getNumOfAnswers(), "single");

				if (validator.validate(in)) {
					Output.printWithoutNewLine("Enter new value: ");
					int index = in.toLowerCase().charAt(0) - 'a';

					in = Input.getInput();
					if (!in.isEmpty()) {
						choices.set(index, in);
					} else {
						Output.printWithNewLine("Cannot have empty value.");
						continue;
					}
				} else {
					Output.printWithNewLine("Please enter valid input.");
				}

			}
		}

	}

	@Override
	public void create() {
		super.getPromptFromUser();
		super.getMultipleAnswersFromUser();

		int i = 1;
		String in = "";

		while (!in.equals("q")) {
			Output.printWithNewLine("Enter Choice #" + i + " (q to finish).");

			in = Input.getInput();

			if (in.isEmpty()) {
				Output.printWithNewLine("Cannot enter empty choice");
				continue;
			}

			if (!in.equals("q")) {
				addChoice(in);
			}
			i++;
		}

	}

	private void displayChoices() {
		char letter = 'A';
		for (String choice : choices) {
			Output.printWithoutNewLine(letter + ": " + choice + "\t");
			letter++; // Move to the next letter
		}
		Output.printWithNewLine("");
	}

	@Override
	public void display() {
		Output.printWithNewLine(super.getPrompt());
		Output.printWithNewLine(String.format(
				"This question allows %d answer(s). Please separate multiple answers " + "with a comma (e.g. a, b, c).",
				super.getNumOfAnswers()));
		displayChoices();

	}

	@Override
	public void edit() {
		super.askUserToChangePrompt();
		super.askUserToChangeMultipleAnswers();

		while (true) {
			boolean exit = false;
			Output.printWithNewLine("1. Delete Choice(s)");
			Output.printWithNewLine("2. Add Choice(s)");
			Output.printWithNewLine("3. Edit Choice(s)");
			Output.printWithNewLine("4. Quit");

			String in = Input.getInput();

			switch (in) {
			case "1":
				userDeleteChoices();
				break;
			case "2":
				userAddChoices();
				break;
			case "3":
				userEditChoices();
				break;
			case "4":
				exit = true;
				break;
			default:
				Output.printWithNewLine("Invalid input.");
			}

			if (exit) {
				break;
			}
		}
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
				resp.addResponse(answer + ": " + choices.get(index));
			}

		}

		return resp;
	}

	@Override
	public void tabulate(ArrayList<QuestionResponse> responses) {
		HashMap<Character, Integer> map = new HashMap<Character, Integer>();

		for (QuestionResponse qr : responses) {
			for (String resp : qr.getResponses()) {
				Character choice = resp.toUpperCase().charAt(0);

				if (map.containsKey(choice)) {
					map.put(choice, map.get(choice) + 1);
				} else {
					map.put(choice, 1);
				}
			}
		}

		char letter = 'A';
		for (String choice : choices) {
			int num = map.containsKey(letter) ? map.get(letter) : 0;

			Output.printWithNewLine(letter + ": " + num);
			letter++;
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
