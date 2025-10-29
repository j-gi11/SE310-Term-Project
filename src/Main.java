public class Main {

	public static void main(String[] args) {
		SurveyDriver sDriver = new SurveyDriver();
		TestDriver tDriver = new TestDriver();

		while (true) {
			printMenu();
			Output.printWithoutNewLine("> ");
			String in = Input.getInput();
			in = in.strip();
			switch (in) {
			case "1":
				sDriver.start();
				break;
			case "2":
				tDriver.start();
				break;
			case "3":
				return;
			default:
				Output.printWithNewLine("Enter valid input");
				break;
			}
		}

	}

	private static void printMenu() {
		Output.printWithNewLine("1. Survey");
		Output.printWithNewLine("2. Test");
		Output.printWithNewLine("3. Exit");
	}
}
