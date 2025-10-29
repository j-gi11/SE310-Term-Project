import Validators.IntegerWithinRangeValidator;
import Validators.Validator;

public class Editor implements Handler {
	private boolean isTest;

	public Editor(boolean isTest) {
		this.isTest = isTest;
	}

	@Override
	public Survey handle(Survey survey) {
		String in = "";
		Validator validator = new IntegerWithinRangeValidator(1, survey.getQuestions().size());

		while (!in.equals("q")) {
			survey.display();

			Output.printWithoutNewLine("Enter the number of the question you wish to edit (q to return): ");
			in = Input.getInput();

			if (!validator.validate(in)) {
				Output.printWithNewLine("Invalid input.");
				continue;
			}
			int index = Integer.parseInt(in) - 1;
			Question q = survey.getQuestions().get(index);
			q.edit();
			if (isTest && q.isGradable) {
				((Test) (survey)).userChangeCorrectAnswer(q, index);
			}
		}

		return survey;
	}
}
