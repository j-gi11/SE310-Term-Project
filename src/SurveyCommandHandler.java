public class SurveyCommandHandler {
	Taker surveyTaker;
	Creator creator;
	Displayer displayer;
	Loader loader;
	Editor editor;
	Tabulator tabulator;

	public SurveyCommandHandler() {
		surveyTaker = new Taker(false);
		creator = new Creator(false);
		displayer = new Displayer(false);
		loader = new Loader(false);
		editor = new Editor(false);
	}

	public Survey handleCommand(String in, Survey currentSurvey) {
		switch (in) {
		case "1":
			if (currentSurvey != null) {
				Output.printWithNewLine("Save current survey before creating a new one.");
				return currentSurvey;
			}

			currentSurvey = creator.handle(currentSurvey);
			break;
		case "2":
			displayer.handle(null);
			break;
		case "3":
			if (currentSurvey != null) {
				Output.printWithNewLine("Save current survey before loading new one.");
				return currentSurvey;
			}

			currentSurvey = loader.handle(null);
			break;
		case "4":
			if (currentSurvey == null) {
				Output.printWithNewLine("You must have a survey loaded in order to save it.");
				return null;
			}
			currentSurvey.display();
			FileHandler.saveSurvey(currentSurvey);
			FileHandler.saveResponses(currentSurvey, false);

			currentSurvey = null;
			break;
		case "5":
			if (currentSurvey == null) {
				Output.printWithNewLine("You must have a survey loaded in order to take it.");
				return null;
			}
			currentSurvey = surveyTaker.handle(currentSurvey);
			FileHandler.saveResponses(currentSurvey, false);
			break;
		case "6":
			if (currentSurvey == null) {
				Output.printWithNewLine("You must have a survey loaded in order to modify it.");
				return null;
			}

			currentSurvey = editor.handle(currentSurvey);
			break;
		case "7":
			tabulator = new Tabulator(true);
			tabulator.handle(null);
			break;
		default:
			Output.printWithNewLine("Invalid command.");
			break;
		}
		return currentSurvey;
	}
}
