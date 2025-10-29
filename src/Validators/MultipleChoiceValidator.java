package Validators;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MultipleChoiceValidator implements Validator {
	private ArrayList<String> choices;
	private int numOfChoices;
	private String type;

	public MultipleChoiceValidator(ArrayList<String> choices, int numOfChoices, String type) {
		this.choices = choices;
		this.numOfChoices = numOfChoices;
		this.type = type;
	}

	@Override
	public boolean validate(String input) {
		String[] split = input.split(",");

		if (type == "single") {
			if (split.length != 1) {
				return false;
			}

			if (split[0].length() != 1) {
				return false;
			}

			int index = split[0].toLowerCase().charAt(0) - 'a';
			if (index < 0 || index >= choices.size()) {
				return false;
			}
			return true;
		}

		if (type == "answer") {
			Set<String> seen = new HashSet<>();

			if (split.length != numOfChoices) {
				return false;
			}

			for (String str : split) {
				str = str.strip();

				if (str.length() > 1 || str.length() < 1) {
					return false;
				}

				// duplicate answers
				if (!seen.add(str)) {
					return false;
				}

				// check if options within range
				int index = str.toLowerCase().charAt(0) - 'a';
				if (index < 0 || index >= choices.size()) {
					return false;
				}

			}
			return true;
		}
		return true;
	}
}
