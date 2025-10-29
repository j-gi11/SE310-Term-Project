import java.io.Serializable;
import java.util.ArrayList;

public class QuestionResponse implements Serializable {
	private static final long serialVersionUID = 1L;
	private ArrayList<String> responses;

	public QuestionResponse() {
		responses = new ArrayList<String>();
	}

	public void addResponse(String resp) {
		responses.add(resp);
	}

	public void removeResponse(int index) {
		if (index >= 0 && index < responses.size()) {
			responses.remove(index);
		} else {
			System.out.println("cant remove response, index out of bounds");
		}
	}

	public String getSingleResponse(int index) {
		if (index >= 0 && index < responses.size()) {
			return responses.get(index);
		} else {
			System.out.println("cant get response, index out of bounds");
			return "";
		}
	}

	public ArrayList<String> getResponses() {
		return responses;
	}

	public void display() {
		for (String resp : responses) {
			Output.printWithNewLine(resp);
		}
	}
}
