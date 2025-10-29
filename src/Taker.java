import java.util.ArrayList;

public class Taker implements Handler {
	private boolean isTest;

	public Taker(boolean isTest) {
		this.isTest = isTest;
	}

	@Override
	public Survey handle(Survey survey) {
		SurveyResponse sr = isTest ? new TestResponse() : new SurveyResponse();
		ArrayList<Question> questions = survey.getQuestions();

		for (int i = 0; i < questions.size(); i++) {
			Output.printWithoutNewLine((i + 1) + ") ");
			QuestionResponse qr = questions.get(i).getResponse();
			sr.addQuestionResponse(qr);
		}

		survey.addResponse(sr);
		return survey;
	}
}
