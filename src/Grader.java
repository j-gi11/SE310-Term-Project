import java.io.File;
import java.text.DecimalFormat;
import java.util.HashMap;

public class Grader implements Handler {

	private Test getTestFromUser() {
		String dirString = "Tests/";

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
			Output.printWithoutNewLine("Enter the corresponding number of the test you want to display: ");
			in = Input.getInput();

			if (fileMap.containsKey(in)) {
				Survey t = FileHandler.loadSurvey(
						dirString + "/" + fileMap.get(in).getName() + "/" + fileMap.get(in).getName() + ".ser");
				return (Test) t;
			} else {
				Output.printWithNewLine("Invalid input.");
			}
		}
		return null;
	}

	@Override
	public Survey handle(Survey survey) {
		Test test = getTestFromUser();
		SurveyResponse sr = getResponseFromUser(test);
		if (sr == null) {
			Output.printWithNewLine("No responses yet");
			return null;
		}

		int numOfQuestions = test.getQuestions().size();
		int numOfCorrectAnswers = 0;
		int numOfUngradable = 0;

		for (int i = 0; i < numOfQuestions; i++) {
			Question q = test.getQuestions().get(i);
			if (q.isGradable()) {
				QuestionResponse correctAnswer = test.getCorrectAnswers().getSingleQuestionResponse(i);
				QuestionResponse response = sr.getSingleQuestionResponse(i);
				boolean correct = q.isCorrectAnswer(correctAnswer, response);

				if (correct) {
					numOfCorrectAnswers++;
				}

			} else {
				numOfUngradable++;
			}
		}
		DecimalFormat df = new DecimalFormat("#.##");

		String grade = df.format(((float) numOfCorrectAnswers / numOfQuestions) * 100);
		String gradable = df.format(((float) numOfQuestions - numOfUngradable) / numOfQuestions * 100);
		Output.printWithNewLine(String.format(
				"You received an %s%% on the test. The test was worth 100 points, but "
						+ "only %s of those points could be auto graded because there was %d essay question(s).\n",
				grade, gradable, numOfUngradable));

		return survey;
	}

	private SurveyResponse getResponseFromUser(Test test) {
		String dirString = "Tests/" + test.getName() + "/Responses";

		File directory = new File(dirString);
		HashMap<String, File> fileMap = new HashMap<String, File>();

		File[] files = directory.listFiles();

		if (files != null) {
			int i = 1;
			for (File file : files) {
				if (!file.isDirectory()) {
					System.out.println(i + ": " + file.getName());
					fileMap.put(Integer.toString(i), file);
					i++;
				}
			}
		}

		boolean valid = false;
		String in;

		if (files.length < 1) {
			return null;
		}

		while (!valid) {
			Output.printWithoutNewLine("Enter the corresponding number of the response you want to grade: ");
			in = Input.getInput();

			if (fileMap.containsKey(in)) {
				Output.printWithNewLine("" + fileMap.get(in));
				SurveyResponse sr = FileHandler.loadResponse("" + fileMap.get(in));
				return sr;
			} else {
				Output.printWithNewLine("Invalid input.");
			}
		}
		return null;
	}
}
