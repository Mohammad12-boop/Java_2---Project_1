package project_Gaza_;

import java.util.InputMismatchException;
import java.lang.CloneNotSupportedException;


public abstract class Person implements Cloneable { //----------------> An abstract class person and implements Cloneable.
	                                  //Attributes:
	private String ID;                //ID-------->String.
	private String Name;              //Name------->String.
	private int Age;                  //Age--------->int.
	private String Gender;            //Gender------->String.
	private String Address;           //Address------->String.
	private String ContactInfo;       //ContactInfo---->String.
	
	
	public Person() { //--------------> No-argument constructor for Person class.
		
		this.ID=null;
		this.Name=null;
		this.Age=0;
		this.Gender=null;
		this.Address=null;
		this.ContactInfo=null;
	}
	
	
	public Person(String ID, String Name, int Age, String Gender, String Address, String ContactInfo) { //-------------> Parameterized constructor for Person class.
		
		this.ID=ID;
		this.Name=Name;
		setAge(Age);
		setGender(Gender);
		this.Address=Address;
		this.ContactInfo=ContactInfo;
	}
	
	
	public String getID() { //-------------------> setters and getters: 
		                                             
		return this.ID;
	}
	
	
	public void setID(String ID) {
		
		this.ID = ID;
	}
	
	
	public String getName() {
		
		return this.Name;
	}
	
	
	public void setName(String Name) {
		
		this.Name = Name;
	}
	
	
	public int getAge() {
		
		return this.Age;
	}
	
	
	public void setAge(int Age) throws  IllegalArgumentException, InputMismatchException{ //---------> In this setter of age we throws an  IllegalArgumentException and InputMismatchException.
		
		if (Age>0 && Age<=120) {
			
			this.Age = Age;
		}else {
			
			throw new IllegalArgumentException("Age cannot be negative and cannot be more than 120"); //-------------> If the user enter negative age or more than 120 it will throw this exception with my implementation message.
		}
		
	}
	
	
	public String getGender() {
		
		return this.Gender;
	}
	
	
	public void setGender(String Gender) {
		
		if(Gender.equalsIgnoreCase("M") || Gender.equalsIgnoreCase("F")) { //-----------------> Here we accept just two choices (M\F).
			
			this.Gender = Gender;
		
		}else {
			
			System.out.println("invalid gender !!");
		}
	}
	
	
	public String getAddress() {
		
		return this.Address;
	}
	
	
	public void setAddress(String Address) {
		
		this.Address = Address;
	}
	
	
	public String getContactInfo() {
		
		return this.ContactInfo;
	}
	
	
	public void setContactInfo(String ContactInfo) {
		
		this.ContactInfo = ContactInfo;
	}

	
	public String toString() { //----------------------> This method to display the representation of the object(Person).
		
		return "Person {ID=" + ID + ", Name=" + Name + ", Age=" + Age + ", Gender=" + Gender + ", Address=" + Address
				+ ", ContactInfo=" + ContactInfo ;
	}
	
	
	public Object clone() { //---------------------------> This method to deep copy of object(Person).
		
		try {
			
			return super.clone();
			
		}catch (CloneNotSupportedException ex) {
			
			return null;
		}
	} 
}
