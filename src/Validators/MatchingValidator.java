package Validators;

import java.util.ArrayList;

public class MatchingValidator implements Validator {
	private ArrayList<String> left;
	private ArrayList<String> right;
	private String type;

	public MatchingValidator(ArrayList<String> left, ArrayList<String> right, String type) {
		this.left = left;
		this.right = right;
		this.type = type;
	}

	@Override
	public boolean validate(String input) {
		if (type.equals("left")) {
			return validateLeft(input);
		}

		if (type.equals("right")) {
			return validateRight(input);
		}

		String[] split = input.split(" ");

		if (split.length != 2) {
			return false;
		}

		if (!validateLeft(split[0]) || !validateRight(split[1])) {
			return false;
		}

		return true;
	}

	private boolean validateRight(String input) {
		input = input.trim();
		if (input.isEmpty()) {
			return false;
		}

		int index;

		try {
			index = Integer.parseInt(input);
		} catch (NumberFormatException e) {
			return false;
		}

		if (index > right.size() || index <= 0) {
			return false;
		}

		return true;
	}

	private boolean validateLeft(String input) {
		input = input.trim();
		if (input.length() > 1 || input.length() < 1) {
			return false;
		}

		int index = input.toUpperCase().charAt(0) - 'A';

		if (index >= left.size() || index < 0) {
			return false;
		}

		return true;
	}
}
