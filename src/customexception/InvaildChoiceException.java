package customexception;

public class InvaildChoiceException extends Exception{

	private String message;
	
	public InvaildChoiceException(String message) {
		this.message=message;
	}
	
	@Override
	public String getMessage() {
		return message;
	}
}
