package Validators;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class DateValidator implements Validator {
	private int numOfAnswers;

	public DateValidator(int numOfAnswers) {
		this.numOfAnswers = numOfAnswers;
	}

	@Override
	public boolean validate(String input) {
		String[] split = input.split(",");
		Set<String> seen = new HashSet<>();

		if (split.length > numOfAnswers || split.length < numOfAnswers) {
			return false;
		}

		for (String answer : split) {
			answer = answer.strip();
			if (!isValidDate(answer)) {
				return false;
			}

			if (!seen.add(answer)) {
				return false;
			}

		}

		return true;
	}

	private boolean isValidDate(String dateString) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("M/d/yyyy");
		dateFormat.setLenient(false);

		try {
			Date parsedDate = dateFormat.parse(dateString);

			String formattedDate = dateFormat.format(parsedDate);
			return dateString.equals(formattedDate);
		} catch (ParseException e) {
			return false;
		}
	}

}
