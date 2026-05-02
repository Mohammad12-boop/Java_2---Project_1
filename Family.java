package project_Gaza_;

import java.util.ArrayList;
import java.lang.CloneNotSupportedException;

public class Family implements Sortable, Cloneable { //----------------> An class family and implements Sortable(interface), Cloneable(deep copy).                                        
																   //Attributes:
	private String familyName;                                    //Family name-->String
	private ArrayList<Person>members=new ArrayList<>();          //Arraylist of members-->Person
	private ArrayList<Person>parents=new ArrayList<>(); 		//Arraylist of parents-->Person
	
	
	public Family() { //-----------> No-argument constructor for Family class.
	
		this.familyName=null;
	}
	
	
	public Family(String familyName) { //------------> Parameterized constructor for Family class.

		this.familyName = familyName;
	}

	
	public boolean addMember(Person member,String roleInFamily) throws ParentsNotIncludedException{ //--------------> This method to add members in arraylist of members and throws my custom exception(ParentsNotIncludedException). 
		
		if (parents.size()<2 && (roleInFamily.equalsIgnoreCase("son") || roleInFamily.equalsIgnoreCase("daughter"))) { //-----> Here we check if parent list is less than 2 and the role of this member is son Or daughter,
			
			throw new ParentsNotIncludedException("Parents must be added to the family before members"); //-----------------> It will throw my custom exception(ParentsNotIncludedException).
			
		}else { //------------> But if the parents are 2 it will start add this member.
			
			if (roleInFamily.equalsIgnoreCase("son") || roleInFamily.equalsIgnoreCase("daughter") || roleInFamily.equalsIgnoreCase("dad") || roleInFamily.equalsIgnoreCase("mom")) {
			
				for (int i=0;i<members.size();i++) {
			
					if (members.get(i).getID()==member.getID()) {
				
						System.out.println("this member is already exists !\n"); //-----> If the member (we want to add) is already found in the arraylist of members
						return false;                                           //-----> It will display this massage because we don't want to add it again.
					}
				}
				members.add(member); //---------------------------------------> But if the member (we want to add) is not found in the arraylist of members
				System.out.println("added member successfully !\n"); //------> It will successfully added member.
			}
		
			return true;
		}
	}
	
	
	public boolean removeMember(Person member) { //---------------> This method to remove a member with all his information in the arraylist of members.
		
		for (int i=0;i<members.size();i++) {
			
			if (members.get(i).getID()==member.getID()) {
				
				members.remove(i); //-----------------------------------------> If the member (we want to remove) is already found in the arraylist of members
				System.out.println("removed member successfully !\n"); //----> It will successfully removed member.
				return true;
			}
		}
		
		System.out.println("this member is not found !\n"); //----------> But if the member (we want to remove) is not found in the arraylist of members
		return false;                                      //----------> It will display this massage because we cann't remove not exist member.
	}
	
	
	public ArrayList<Person> getMembers() { //------------> This method to return the list of members to display it or when we call it.
		
		return this.members;
	}
	
	
	public boolean addParent(Person parent) throws InvalidParentsInFamily { //------------> This method to add parents in arraylist of parents and throws my custom exception(InvalidParentsInFamily).
		
		if (parents.size()>=2) { //-------------> Here we check if the list of parents is 2,
			
			throw new InvalidParentsInFamily("A family can have at most two parents."); //---------> It will throw my custom exception(InvalidParentsInFamily).
			
		}else { //---------> But if the list off parents is not 2 it will start add this parent.
			
			for (int i=0;i<parents.size();i++) {
			
				if (parents.get(i).getID()==parent.getID()) {
				
					System.out.println("this parent is already exists !\n"); //--------> If the parent (we want to add) is already found in the arraylist of parents
					return false;                                           //--------> It will display this massage because we don't want to add it again.
				}
			}
		
			parents.add(parent); //--------------------------------------> But if the parent (we want to add) is not found in the arraylist of parents
			System.out.println("added parent successfully !\n"); //-----> It will successfully added parent.
			return true; 
			
		}                           				  
	}
	
	
	public boolean removeParent(Person parent) { //--------------> This method to remove a parent with all his information in the arraylist of parents.
		
		for (int i=0;i<parents.size();i++) {
			
			if (parents.get(i).getID()==parent.getID()) {      
				
				parents.remove(i); //------------------------------------------> If the parent (we want to remove) is already found in the arraylist of parents
				System.out.println("removed parent successfully !\n"); //-----> It will successfully removed parent.
				return true;
			}
		}
		
		System.out.println("this parent is not found !\n"); //---------> But if the parent (we want to remove) is not found in the arraylist of parents
		return false;                                      //---------> It will display this massage because we cann't remove not exist parent.
	}
	
	
	public ArrayList<Person> getParents() { //---------> This method to return the list of parents to display it or when we call it.
		
		return this.parents;
	}
	
	
	public String getFamilyName() { //------------> This method to return the family name to display it or when we call it.
		
		return this.familyName;
	}
	
	
	public void setFamilyName(String familyName) { //----------> This method to set name for the family and store it.
		
		this.familyName=familyName;
	}

	
	public String toString() { //------------> This method to display the representation of the object(Family).
		
		return "\nFamily {familyName=" + familyName + ",\n\nmembers=" + members + ",\n\nparents=" + parents + "}\n\n";
	}

	
	public boolean equals(Object obj) { //------------> This method to compare two different families and return true if they have the same number of martyrs.
		
		int n1=0;
		int n2=0;
		
		if (obj instanceof Family) {
			
			for (int i=0;i<this.members.size();i++) {
				
				if (members.get(i) instanceof  Martyr) { //---------> InstanceOf means this object(member) build in the martyr class or not.  
				
					n1++;
				}
			}
			
			for (int i=0;i<((Family)obj).members.size();i++) {
				
				if (((Family)obj).members.get(i) instanceof  Martyr) { //--------> InstanceOf means this object(member) build in the martyr class or not.  
				
					n2++;
				}
			}
		}
		
		if (n1==n2) {
				
				System.out.println("these two families are equals because they have the same number of martyrs !"); //-------> If the two families are same in number of martyrs it will display this message.
				return true;
			}else {
				
				System.out.println("these two families are not equals because they have not the same number of martyrs !"); //-----> But if the two families are not same in number of martyrs it will display this message.
				return false;
			}
	}

	
	public ArrayList<Family> sortByMartyrs(ArrayList<Family> families) { //--------------> This method to sort the list of families by the number of martyrs.
		
		Manager m=new Manager(); //---------------> Here we create a new manager to store all information of the given list and can use the manager's methods.
		
		for (int i=0;i<families.size();i++) {
			
			m.addFamily(families.get(i));
		}
		
		for (int i=0;i<m.getFamilies().size();i++) {
			
			for (int j=i+1;j<m.getFamilies().size();j++) {
				
				if (m.calculateFamilyStatistics(m.getFamilies().get(i).getFamilyName()).get(0) < m.calculateFamilyStatistics(m.getFamilies().get(j).getFamilyName()).get(0)) {
				
					Family temp=m.getFamilies().get(i);
					m.getFamilies().set(i, m.getFamilies().get(j)); //-----------------> Here we comparing between all families and sorting the list by number of martyrs.
					m.getFamilies().set(j,temp);
					
				}
			}	
		}
			
		return m.getFamilies(); //----------> Return the list after sorting it.
	}
	
	
	public ArrayList<Family> sortByOrphans(ArrayList<Family> families) { //--------------> This method to sort the list of families by the number of orphans.
		
		Manager m=new Manager(); //------------------> Here we create a new manager to store all information of the given list and can use the manager's methods.
		
		for (int i=0;i<families.size();i++) {
			
			m.addFamily(families.get(i));
		}
		
		for (int i=0;i<m.getFamilies().size();i++) {
			
			for (int j=i+1;j<m.getFamilies().size();j++) {
				
				if (m.calculateFamilyStatistics(m.getFamilies().get(i).getFamilyName()).get(1) < m.calculateFamilyStatistics(m.getFamilies().get(j).getFamilyName()).get(1)) {
				
					Family temp=m.getFamilies().get(i);
					m.getFamilies().set(i, m.getFamilies().get(j)); //----------------> Here we comparing between all families and sorting the list by number of orphans.
					m.getFamilies().set(j,temp);
					
				}
			}	
		}
		
		return m.getFamilies(); //------------> Return the list after sorting it.
	}
	
	
	public Object clone() { //---------------------------> This method to deep copy of object(Family).
		
		try {
			
			return super.clone();
			
		}catch (CloneNotSupportedException ex) {
			
			return null;
		}
	}
}
