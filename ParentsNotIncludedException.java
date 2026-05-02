package project_Gaza_;

public class ParentsNotIncludedException extends Exception{ //----------> My custom exception class and extends Exception class for the error display when I try to add members before add the parents.
	
	private String myMsg=""; //------------------------> Attribute : myMsg.               
	
	
	public ParentsNotIncludedException() { //--------------------> No-arg constructor for ParentsNotIncludedException class.
		
		myMsg="Invalid member. parents must be added before it";
	}
	
	
	public ParentsNotIncludedException(String userMsg) { //---------------> Parameterized constructor for ParentsNotIncludedException class.
		
		myMsg=userMsg;
	}
	
	
	public String toString() { //---------------> This method to display the representation of the object(ParentsNotIncludedException).
		
		return myMsg;
	}
}
