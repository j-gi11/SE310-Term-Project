import java.io.File;
import java.util.HashMap;

public class Displayer implements Handler {
	private boolean isTest;
	private Boolean withAnswers;

	public Displayer(boolean isTest) {
		this.isTest = isTest;
	}

	public Displayer(boolean isTest, boolean withAnswers) {
		this.isTest = isTest;
		this.withAnswers = withAnswers;
	}

	@Override
	public Survey handle(Survey survey) {
		String dirString = isTest ? "Tests/" : "Surveys/";

		File directory = new File(dirString);
		HashMap<String, File> fileMap = new HashMap<String, File>();

		File[] files = directory.listFiles();

		if (files != null) {
			int i = 1;
			for (File file : files) {
				if (file.isDirectory()) {
					System.out.println(i + ": " + file.getName());
					fileMap.put(Integer.toString(i), file);
					i++;
				}
			}
		}

		boolean valid = false;
		String in;

		while (!valid) {
			Output.printWithoutNewLine("Enter the corresponding number of the test/survey you want to display: ");
			in = Input.getInput();

			if (fileMap.containsKey(in)) {
				displaySurvey(fileMap.get(in), dirString);
				valid = true;
			} else {
				Output.printWithNewLine("Invalid input.");
			}
		}

		return null;
	}

	private void displaySurvey(File file, String dirString) {
		Survey survey = FileHandler.loadSurvey(dirString + file.getName() + "/" + file.getName() + ".ser");

		if (isTest && withAnswers) {
			Test x = (Test) survey;
			x.displayWithCorrectAnswers();
		} else {
			survey.display();
		}
	}

}
