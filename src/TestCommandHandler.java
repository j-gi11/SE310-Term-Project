public class TestCommandHandler {
	Taker taker;
	Creator creator;
	Displayer displayer;
	Loader loader;
	Editor editor;
	Tabulator tabulator;
	Grader grader;

	public TestCommandHandler() {
		taker = new Taker(true);
		creator = new Creator(true);
		loader = new Loader(true);
		editor = new Editor(true);
		tabulator = new Tabulator(false);
		grader = new Grader();
	}

	public Survey handleCommand(String in, Survey currentTest) {
		switch (in) {
		case "1":
			if (currentTest != null) {
				Output.printWithNewLine("Save current test before creating a new one.");
				return currentTest;
			}
			currentTest = creator.handle(null);
			break;
		case "2":
			displayer = new Displayer(true, false);
			displayer.handle(null);
			break;
		case "3":
			displayer = new Displayer(true, true);
			displayer.handle(null);
			break;
		case "4":
			if (currentTest != null) {
				Output.printWithNewLine("Save current test before loading a new one");
				return currentTest;
			}
			currentTest = loader.handle(null);
			break;
		case "5":
			if (currentTest == null) {
				Output.printWithNewLine("You must load a test in order to save it");
				return null;
			}
			currentTest.display();
			FileHandler.saveTest((Test) currentTest);
			FileHandler.saveResponses(currentTest, true);

			currentTest = null;
			break;
		case "6":
			if (currentTest == null) {
				Output.printWithNewLine("You must have a test loaded in order to take it.");
				return null;
			}
			currentTest = taker.handle(currentTest);
			FileHandler.saveTest((Test) currentTest);
			FileHandler.saveResponses(currentTest, true);
			break;
		case "7":
			if (currentTest == null) {
				Output.printWithNewLine("You must have a test loaded in order to modify it.");
				return null;
			}

			currentTest = editor.handle(currentTest);
			FileHandler.saveTest((Test) currentTest);
			FileHandler.saveResponses((Test) currentTest, true);
			break;
		case "8":
			tabulator.handle(null);
			break;
		case "9":
			grader.handle(null);
			break;
		default:
			Output.printWithNewLine("Invalid input");
			break;
		}

		return currentTest;
	}
}
