package project_Gaza_;

public class InvalidParentsInFamily extends Exception{ //-----------------> My custom exception class and extends Exception class for the error display when I try to add more than two parents.

	private String myMsg=""; //---------------> Attribute : myMsg.
	
	
	public InvalidParentsInFamily() { //-------------------------------> No-arg constructor for InvalidParentsInFamily class.
		
		myMsg="Invalid parent. Family can have at most two parents.";
	}
	
	
	public InvalidParentsInFamily(String userMsg) { //-----------------> Parameterized constructor for InvalidParentsInFamily class.
		
		myMsg=userMsg;
	}
	
	
	public String toString() { //-----------------> This method to display the representation of the object(InvalidParentsInFamily).
		
		return myMsg;
	}
}
