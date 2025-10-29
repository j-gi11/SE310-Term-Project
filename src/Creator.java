public class Creator implements Handler {
	private Boolean isTest = null;

	public Creator(boolean isTest) {
		this.isTest = isTest;
	}

	@Override
	public Survey handle(Survey survey) {
		String name = getSurveyNameFromUser();
		Survey newSurvey = isTest ? new Test(name) : new Survey(name);
		String in = "";

		while (!in.equals("7")) {
			printMenu();
			Output.printWithoutNewLine("> ");
			in = Input.getInput();
			Question toAdd = null;

			switch (in) {
			case "1":
				Output.printWithNewLine("Creating new True/False Question");
				toAdd = new TrueFalse();
				toAdd.create();
				break;
			case "2":
				Output.printWithNewLine("Creating new Multiple Choice Question");
				toAdd = new MultipleChoice();
				toAdd.create();
				break;
			case "3":
				Output.printWithNewLine("Creating new Short Answer Question");
				toAdd = new ShortAnswer();
				toAdd.create();
				break;
			case "4":
				Output.printWithNewLine("Creating new Essay Question");
				toAdd = new Essay();
				toAdd.create();
				break;
			case "5":
				Output.printWithNewLine("Creating new Valid Date Question");
				toAdd = new ValidDate();
				toAdd.create();
				break;
			case "6":
				Output.printWithNewLine("Creating new Matching Question");
				toAdd = new Matching();
				toAdd.create();
				break;
			case "7":
				continue;
			default:
				Output.printWithNewLine("Invalid input.");
				break;
			}
			newSurvey.addQuestion(toAdd);

			if (isTest && toAdd.isGradable()) {
				Output.printWithNewLine("\nPlease enter the correct answer for this question");
				QuestionResponse qr = toAdd.getResponse();
				((Test) newSurvey).addCorrectAnswer(qr);
			}

			if (isTest && !toAdd.isGradable) {
				((Test) (newSurvey)).addCorrectAnswer(null);
			}
		}
		return newSurvey;
	}

	public String getSurveyNameFromUser() {
		String in;
		while (true) {
			Output.printWithoutNewLine("Enter the name of this survey/test: ");
			in = Input.getInput();

			if (in.isEmpty() || in.isBlank()) {
				Output.printWithNewLine("Invalid input.");
				continue;
			}
			break;
		}

		return in;
	}

	private void printMenu() {
		Output.printWithNewLine("1) Add a new T/F question");
		Output.printWithNewLine("2) Add a new multiple-choice question");
		Output.printWithNewLine("3) Add a new short answer question");
		Output.printWithNewLine("4) Add a new essay question");
		Output.printWithNewLine("5) Add a new date question");
		Output.printWithNewLine("6) Add a new matching question");
		Output.printWithNewLine("7) Return to previous menu");
	}

}
