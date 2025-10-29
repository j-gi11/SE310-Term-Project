package Validators;

public class ShortAnswerValidator implements Validator {
	private final int maxWords;

	public ShortAnswerValidator(int maxWords) {
		this.maxWords = maxWords;
	}

	@Override
	public boolean validate(String input) {
		String[] split = input.split(" ");
		if (split.length > maxWords) {
			return false;
		}
		return true;
	}
}
