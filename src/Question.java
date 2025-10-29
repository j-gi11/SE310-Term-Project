import java.io.Serializable;
import java.util.ArrayList;

import Validators.IntegerWithinRangeValidator;
import Validators.Validator;
import Validators.YesOrNoValidator;

public abstract class Question implements Serializable {
	private static final long serialVersionUID = 1L;
	protected boolean isGradable;
	private String prompt;
	private boolean multipleAnswers;
	private int numOfAnswers;

	public Question() {
		prompt = "";
		multipleAnswers = false;
		numOfAnswers = 0;
	}

	public Question(String prompt, boolean multipleAnswers) {
		this.prompt = prompt;
		this.multipleAnswers = multipleAnswers;
	}

	public String getPrompt() {
		return this.prompt;
	}

	public void setPrompt(String prompt) {
		this.prompt = prompt;
	}

	public boolean hasMultipleAnswers() {
		return multipleAnswers;
	}

	public void setMultipleAnswers(boolean multipleAnswers) {
		this.multipleAnswers = multipleAnswers;
	}

	protected void getPromptFromUser() {
		Output.printWithoutNewLine("Please enter a prompt for the question: ");
		prompt = Input.getInput();
	}

	protected int getNumOfAnswers() {
		return numOfAnswers;
	}

	protected void setNumOfAnswers(int num) {
		this.numOfAnswers = num;
	}

	protected void askUserToChangePrompt() {
		boolean valid = false;
		String in = "";
		Output.printWithoutNewLine("Do you wish to change the prompt? (y/n): ");
		Validator validator = new YesOrNoValidator();

		while (!valid) {
			in = Input.getInput();
			valid = validator.validate(in);

			if (!valid) {
				Output.printWithoutNewLine("Please enter a valid input (y/n): ");
			}
		}

		if (in.equalsIgnoreCase("y")) {
			getPromptFromUser();
		}
	}

	protected void getMultipleAnswersFromUser() {
		boolean valid = false;
		String in = "";
		Output.printWithoutNewLine("Does this question have multiple responses? (y/n): ");
		Validator validator = new YesOrNoValidator();

		while (!valid) {
			in = Input.getInput();
			valid = validator.validate(in);
			if (!valid) {
				Output.printWithoutNewLine("Please enter valid input (y/n): ");
			}
		}
		multipleAnswers = in.toLowerCase().equals("y");

		if (multipleAnswers) {
			getNumberOfAnswersFromUser();
		} else {
			numOfAnswers = 1;
		}
	}

	protected void getNumberOfAnswersFromUser() {
		boolean valid = false;
		String in = "";
		Validator validator = new IntegerWithinRangeValidator(1, Integer.MAX_VALUE);
		Output.printWithoutNewLine("Enter number of answers: ");

		while (!valid) {
			in = Input.getInput();
			valid = validator.validate(in);

			if (!valid) {
				Output.printWithoutNewLine("Please enter valid integer: ");
			}
		}
		numOfAnswers = Integer.parseInt(in);
	}

	protected void askUserToChangeMultipleAnswers() {

		Output.printWithoutNewLine("Do you wish to change if this question has multiple answers? (y/n): ");
		String in = "";
		boolean valid = false;
		Validator validator = new YesOrNoValidator();

		if (!valid) {
			in = Input.getInput();
			valid = validator.validate(in);

			if (!valid) {
				Output.printWithoutNewLine("Please enter valid input (y/n): ");
			}
		}

		if (in.equalsIgnoreCase("y")) {
			getMultipleAnswersFromUser();
		}
	}

	abstract public void display();

	abstract public void create();

	abstract public void edit();

	abstract public QuestionResponse getResponse();

	abstract public void tabulate(ArrayList<QuestionResponse> responses);

	abstract public boolean isCorrectAnswer(QuestionResponse correctAnswer, QuestionResponse responseAnswer);

	public boolean isGradable() {
		return isGradable;
	}
}
