package project_Gaza_;

public class LivePerson extends Person { //-----------------------> A LivePerson class and extends Person class.
	
	public LivePerson() { //---------> No-argument constructor for LivePerson class.
		
		super();
	}

	
	public LivePerson(String ID, String Name, int Age, String Gender, String Address, String ContactInfo) { //-----------> Parameterized constructor for LivePerson class.
		
		super(ID, Name, Age, Gender, Address, ContactInfo);
	}

	
	public String toString() { //------------> This method to display the representation of the object(LivePerson).
		
		return "\n\tLivePerson {" + super.toString() + "}";
	}
}
