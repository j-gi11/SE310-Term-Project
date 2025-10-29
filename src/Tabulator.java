import java.io.File;
import java.util.HashMap;

public class Tabulator implements Handler {
	private Boolean isSurvey = null;

	public Tabulator(boolean isSurvey) {
		this.isSurvey = isSurvey;
	}

	@Override
	public Survey handle(Survey survey) {
		String dirString = isSurvey ? "Surveys/" : "Tests/";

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
				tabulate(fileMap.get(in), dirString);
				valid = true;
			} else {
				Output.printWithNewLine("Invalid input.");
			}
		}

		return null;
	}

	private void tabulate(File file, String dirString) {
		Survey survey = FileHandler.loadSurvey(dirString + file.getName() + "/" + file.getName() + ".ser");
		survey.tabulate();
	}
}
