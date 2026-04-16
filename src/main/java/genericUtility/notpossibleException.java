package genericUtility;

public class notpossibleException extends RuntimeException {

	public notpossibleException(String message)  {
		super(message);
	}
	
	@Override
	public String toString() {
		return "its is an single select dropdown";
	}
	
	

}
