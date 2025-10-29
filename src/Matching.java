import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import Validators.MatchingValidator;
import Validators.Validator;

public class Matching extends Question implements Serializable {
	private static final long serialVersionUID = 1L;
	private ArrayList<String> left;
	private ArrayList<String> right;

	public Matching() {
		super();
		left = new ArrayList<String>();
		right = new ArrayList<String>();
		isGradable = true;
	}

	public void addLeft(String option) {
		left.add(option);
	}

	public void addRight(String option) {
		right.add(option);
	}

	public void removeLeft(int index) {
		left.remove(index);
	}

	public void removeRight(int index) {
		right.remove(index);
	}

	private void displayLeft() {
		Output.printWithNewLine("Current left side:");
		char letter = 'A';
		for (String option : left) {
			Output.printWithNewLine(letter + ": " + option);
			letter++;
		}

		if (left.size() == 0) {
			Output.printWithNewLine("No options in left side currently.");
		}
	}

	private void displayRight() {
		Output.printWithNewLine("Current right side:");
		int i = 1;
		for (String option : right) {
			Output.printWithNewLine(i + ": " + option);
			i++;
		}

		if (right.size() == 0) {
			Output.printWithNewLine("No options in right side currently.");
		}
	}

	private void userAddRightSide() {
		displayRight();

		int i = right.size() + 1;
		String in = "";
		while (!in.equalsIgnoreCase("q")) {
			Output.printWithoutNewLine("Enter option #" + i + " (q to quit): ");
			in = Input.getInput();

			if (in.isEmpty()) {
				continue;
			}

			if (!in.equalsIgnoreCase("q")) {
				right.add(in);
			}
			i++;
		}
	}

	private void userAddLeftSide() {
		displayLeft();

		char letter = (char) ('A' + left.size());
		String in = "";
		while (!in.equalsIgnoreCase("q")) {
			Output.printWithoutNewLine("Enter option #" + letter + " (q to quit): ");
			in = Input.getInput();

			if (in.isEmpty()) {
				continue;
			}

			if (!in.equalsIgnoreCase("q")) {
				left.add(in);
			}
			letter++;
		}
	}

	private void userRemoveRightSide() {
		String in = "";
		Validator validator = new MatchingValidator(left, right, "right");
		while (!in.equalsIgnoreCase("q")) {
			if (right.size() == 0) {
				return;
			}

			displayRight();
			Output.printWithoutNewLine("Enter the choice you wish to remove (q to quit): ");

			in = Input.getInput();
			if (validator.validate(in)) {
				removeRight(Integer.parseInt(in) - 1);
			} else {
				Output.printWithNewLine("Enter valid input");
			}
		}
	}

	private void userRemoveLeftSide() {
		String in = "";
		Validator validator = new MatchingValidator(left, right, "left");
		while (!in.equalsIgnoreCase("q")) {
			if (left.size() == 0) {
				return;
			}

			displayLeft();
			Output.printWithoutNewLine("Enter the choice you wish to remove (q to quit): ");

			in = Input.getInput();
			if (validator.validate(in)) {
				int index = in.toUpperCase().charAt(0) - 'A';
				removeLeft(index);
			} else {
				Output.printWithNewLine("Enter valid input.");
			}
		}
	}

	private void userEditRightSide() {
		String in = "";
		Validator validator = new MatchingValidator(left, right, "right");
		while (!in.equalsIgnoreCase("q")) {
			if (right.size() == 0) {
				return;
			}

			displayRight();
			Output.printWithoutNewLine("Enter the choice you wish to edit (q to quit): ");

			in = Input.getInput();
			if (validator.validate(in)) {
				int index = Integer.parseInt(in) - 1;
				Output.printWithoutNewLine("Enter new value: ");
				in = Input.getInput();
				if (!in.isEmpty()) {
					right.set(index, in);
				} else {
					Output.printWithNewLine("Cannot be empty string");
				}
			} else {
				Output.printWithNewLine("Enter valid input.");
			}
		}
	}

	private void userEditLeftSide() {
		String in = "";
		Validator validator = new MatchingValidator(left, right, "left");
		while (!in.equalsIgnoreCase("q")) {
			if (left.size() == 0) {
				return;
			}

			displayLeft();
			Output.printWithoutNewLine("Enter the choice you wish to edit (q to quit): ");

			in = Input.getInput();
			if (validator.validate(in)) {
				int index = in.toUpperCase().charAt(0) - 'A';
				Output.printWithoutNewLine("Enter new value: ");
				in = Input.getInput();
				if (!in.isEmpty()) {
					left.set(index, in);
				} else {
					Output.printWithNewLine("Cannot be empty string");
				}
			} else {
				Output.printWithNewLine("Enter valid input.");
			}
		}
	}

	@Override
	public void display() {
		int maxLength = Math.max(left.size(), right.size());
		Output.printWithNewLine(super.getPrompt());
		for (int i = 0; i < maxLength; i++) {
			String leftIndex = (i < left.size()) ? (char) ('A' + i) + ")" : "";
			String leftElement = (i < left.size()) ? left.get(i) : "";

			String rightIndex = (i < right.size()) ? (i + 1) + ")" : "";
			String rightElement = (i < right.size()) ? right.get(i) : "";

			Output.printWithoutNewLine(
					String.format("%-2s %-20s %-2s %-20s%n", leftIndex, leftElement, rightIndex, rightElement));
		}
	}

	@Override
	public void edit() {
		super.askUserToChangePrompt();

		while (true) {
			boolean exit = false;
			Output.printWithNewLine("1. Add Choice(s) to Left Column");
			Output.printWithNewLine("2. Add Choice(s) to Right Column");
			Output.printWithNewLine("3. Remove Choice(s) from Left Column");
			Output.printWithNewLine("4. Remove Choices(s) from Right Column");
			Output.printWithNewLine("5. Edit Choices(s) in Left Column");
			Output.printWithNewLine("6. Edit Choices(s) in Right Column");
			Output.printWithNewLine("7. Quit");

			String in = Input.getInput();

			switch (in) {
			case "1":
				userAddLeftSide();
				break;
			case "2":
				userAddRightSide();
				break;
			case "3":
				userRemoveLeftSide();
				break;
			case "4":
				userRemoveRightSide();
				break;
			case "5":
				userEditLeftSide();
				break;
			case "6":
				userEditRightSide();
				break;
			case "7":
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
	public void create() {
		super.getPromptFromUser();
		userAddLeftSide();
		userAddRightSide();
	}

	@Override
	public QuestionResponse getResponse() {
		QuestionResponse resp = new QuestionResponse();
		HashSet<String> leftSeen = new HashSet<String>();
		String in;
		Validator validator = new MatchingValidator(left, right, "");
		display();
		Output.printWithNewLine("Please enter an answer for every option in the left column.\nEnter as '<Left option> "
				+ "<Right option>'. (e.g. 'A 1')");

		while (leftSeen.size() != left.size()) {
			Output.printWithoutNewLine("> ");
			in = Input.getInput();
			if (validator.validate(in)) {
				String[] split = in.split(" ");

				if (!leftSeen.add(split[0])) {
					Output.printWithNewLine("Answer for " + split[0].toUpperCase() + " already recorded.");
					continue;
				}

				int leftIndex = split[0].toUpperCase().charAt(0) - 'A';
				int rightIndex = Integer.parseInt(split[1]) - 1;
				resp.addResponse(left.get(leftIndex) + " : " + right.get(rightIndex));
			} else {
				Output.printWithNewLine("Enter valid input.");
			}
		}

		return resp;
	}

	@Override
	public void tabulate(ArrayList<QuestionResponse> responses) {
		HashMap<ArrayList<String>, Integer> map = new HashMap<ArrayList<String>, Integer>();

		for (QuestionResponse qr : responses) {
			ArrayList<String> response = new ArrayList<>(qr.getResponses());
			response = convertToChoices(response);
			response.sort((s1, s2) -> {
				String key1 = s1.split(" : ")[0];
				String key2 = s2.split(" : ")[0];
				return key1.compareTo(key2);
			});

			if (map.containsKey(response)) {
				map.put(response, map.get(response) + 1);
			} else {
				map.put(response, 1);
			}
		}

		for (ArrayList<String> resp : map.keySet()) {
			Output.printWithNewLine("" + map.get(resp));
			for (String s : resp) {
				Output.printWithNewLine(s);
			}
			Output.printWithNewLine("");
		}
	}

	private ArrayList<String> convertToChoices(ArrayList<String> response) {
		for (int i = 0; i < response.size(); i++) {
			String[] split = response.get(i).split(":");

			int leftChoice = left.indexOf(split[0].trim());
			int rightChoice = right.indexOf(split[1].trim()) + 1;

			String converted = Character.toString('A' + leftChoice) + " : " + rightChoice;
			response.set(i, converted);
		}

		return response;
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
