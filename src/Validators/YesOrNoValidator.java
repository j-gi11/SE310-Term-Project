package Validators;

public class YesOrNoValidator implements Validator {

	@Override
	public boolean validate(String input) {
		return "y".equalsIgnoreCase(input) || "n".equalsIgnoreCase(input);
	}
}
