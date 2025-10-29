public class TestDriver {
	private Survey currentTest;
	private TestCommandHandler testCommandHandler;

	public TestDriver() {
		Test currentTest = null;
		testCommandHandler = new TestCommandHandler();
	}

	public void start() {
		while (true) {
			printMenu();
			Output.printWithoutNewLine("> ");
			String in = Input.getInput();

			if (in.equals("10")) {
				if (currentTest != null) {
					Output.printWithNewLine("Please save current survey before quitting.");
					continue;
				} else {
					return;
				}
			}

			currentTest = testCommandHandler.handleCommand(in, currentTest);
		}
	}

	private void printMenu() {
		Output.printWithNewLine("1. Create a new Test");
		Output.printWithNewLine("2. Display an existing Test without correct answers");
		Output.printWithNewLine("3. Display an existing Test with correct answers");
		Output.printWithNewLine("4. Load an existing Test");
		Output.printWithNewLine("5. Save the current Test");
		Output.printWithNewLine("6. Take the current Test");
		Output.printWithNewLine("7. Modify the current Test");
		Output.printWithNewLine("8. Tabulate a Test");
		Output.printWithNewLine("9. Grade a Test");
		Output.printWithNewLine("10. Return to the previous menu");
	}
}
