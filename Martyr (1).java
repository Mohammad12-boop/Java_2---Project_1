package project_Gaza_;


public class Martyr extends Person { //-----------------------> A martyr class and extends Person class.
	                                     //Attributes:
	private String DateOfMartyrdom;      //DateOfMartyrdom---->String.
	private String CauseOfDeath;         //CauseOfDeath-------->String.
	private String PlaceOfDeath;         //PlaceOfDeath--------->String.
	
	
	public Martyr() { //-----------------> No-argument constructor for Martyr class.
		
		super();
		this.DateOfMartyrdom=null;
		this.CauseOfDeath=null;
		this.PlaceOfDeath=null;
	}
	
	
	public Martyr(String ID, String Name, int Age, String Gender, String Address, String ContactInfo, String DateOfMartyrdom, String CauseOfDeath, String PlaceOfDeath) { //----> Parameterized constructor for Martyr class.
		
		super(ID, Name, Age, Gender, Address, ContactInfo);
		this.DateOfMartyrdom=DateOfMartyrdom;
		this.CauseOfDeath=CauseOfDeath;
		this.PlaceOfDeath=PlaceOfDeath;
	}

	
	public String getDateOfMartyrdom() { //-----------------------> setters and getters: 
		
		return this.DateOfMartyrdom;
	}
	
	
	public void setDateOfMartyrdom(String DateOfMartyrdom) {
		
		this.DateOfMartyrdom = DateOfMartyrdom;
	}
	
	
	public String getCauseOfDeath() {
		
		return this.CauseOfDeath;
	}
	
	
	public void setCauseOfDeath(String CauseOfDeath) {
		
		this.CauseOfDeath = CauseOfDeath;
	}
	
	
	public String getPlaceOfDeath() {
		
		return this.PlaceOfDeath;
	}
	
	
	public void setPlaceOfDeath(String PlaceOfDeath) {
		
		this.PlaceOfDeath = PlaceOfDeath;
	}

	
	public String toString() { //-------->This method to display the representation of the object(Martyr).
		
		return "\n\tMartyr {"+ super.toString()+", DateOfMartyrdom=" + DateOfMartyrdom + ", CauseOfDeath=" + CauseOfDeath + ", PlaceOfDeath="
				+ PlaceOfDeath   + "}";
	}
}

