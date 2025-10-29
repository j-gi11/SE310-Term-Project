public class SurveyDriver {
	SurveyCommandHandler surveyCommandHandler;
	private Survey currentSurvey;

	public SurveyDriver() {
		currentSurvey = null;
		surveyCommandHandler = new SurveyCommandHandler();
	}

	public void start() {
		while (true) {
			printMenu();
			Output.printWithoutNewLine("> ");
			String in = Input.getInput();

			if (in.equals("8")) {
				if (currentSurvey != null) {
					Output.printWithNewLine("Please save current survey before quitting.");
					continue;
				} else {
					return;
				}
			}

			currentSurvey = surveyCommandHandler.handleCommand(in, currentSurvey);
		}
	}

	private void printMenu() {
		Output.printWithNewLine("1. Create a new Survey");
		Output.printWithNewLine("2. Display an existing Survey");
		Output.printWithNewLine("3. Load an existing Survey");
		Output.printWithNewLine("4. Save the current Survey");
		Output.printWithNewLine("5. Take the current Survey");
		Output.printWithNewLine("6. Modify the current Survey");
		Output.printWithNewLine("7. Tabulate a survey");
		Output.printWithNewLine("8. Return to previous menu");
	}
}
