package Validators;

public class IntegerWithinRangeValidator implements Validator {
	private final int min;
	private final int max;

	public IntegerWithinRangeValidator(int min, int max) {
		this.min = min;
		this.max = max;
	}

	@Override
	public boolean validate(String input) {
		try {
			int num = Integer.parseInt(input);

			if (num < min || num > max) {
				return false;
			}

			return true;
		} catch (NumberFormatException e) {
			return false;
		}

	}
}
