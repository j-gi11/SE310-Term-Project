import java.io.*;
import java.util.ArrayList;

public class FileHandler {
	public static Survey loadSurvey(String file) {
		Survey survey = null;

		try (FileInputStream fileIn = new FileInputStream(file); ObjectInputStream in = new ObjectInputStream(fileIn)) {

			// Deserialize the object
			survey = (Survey) in.readObject();
		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return survey;
	}

	public static void saveSurvey(Survey survey) {
		String surveyName = survey.getName();

		File directory = new File("Surveys/" + surveyName);
		File file = new File(directory, surveyName + ".ser");

		directory.mkdirs();

		try (FileOutputStream fileOut = new FileOutputStream(file);
				ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

			out.writeObject(survey);
			Output.printWithNewLine("Survey saved to: " + file.getPath() + "\n");
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public static void saveTest(Test test) {
		String name = test.getName();

		File directory = new File("Tests/" + name);
		File file = new File(directory, name + ".ser");

		directory.mkdirs();

		try (FileOutputStream fileOut = new FileOutputStream(file);
				ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

			out.writeObject(test);
			Output.printWithNewLine("Survey saved to: " + file.getPath() + "\n");
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public static void saveResponses(Survey survey, boolean isTest) {
		String dirString = isTest ? "Tests/" : "Surveys/";

		String surveyName = survey.getName();

		File directory = new File(dirString + surveyName + "/Responses/");

		directory.mkdirs();

		ArrayList<SurveyResponse> responses = survey.getResponses();

		for (int i = 0; i < responses.size(); i++) {
			File file = new File(directory, "response" + (i + 1) + ".ser");

			try (FileOutputStream fileOut = new FileOutputStream(file);
					ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

				out.writeObject(responses.get(i));
				Output.printWithNewLine("Response saved to: " + file.getPath() + "\n");
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	public static SurveyResponse loadResponse(String file) {
		SurveyResponse sr = null;

		try (FileInputStream fileIn = new FileInputStream(file); ObjectInputStream in = new ObjectInputStream(fileIn)) {

			sr = (SurveyResponse) in.readObject();
		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return sr;
	}
}
