import java.io.File;
import java.util.HashMap;

public class Loader implements Handler {
	private boolean isTest;

	public Loader(boolean isTest) {
		this.isTest = isTest;
	}

	@Override
	public Survey handle(Survey survey) {
		Survey loadedSurvey = null;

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
		File surveyFile = null;

		while (!valid) {
			Output.printWithoutNewLine("Enter the corresponding number of the survey/test: ");
			in = Input.getInput();

			if (fileMap.containsKey(in)) {
				surveyFile = fileMap.get(in);
				valid = true;
			} else {
				Output.printWithNewLine("Invalid input.");
			}
		}

		loadedSurvey = FileHandler.loadSurvey(dirString + surveyFile.getName() + "/" + surveyFile.getName() + ".ser");
		return loadedSurvey;
	}
}
