package project_Gaza_;
import java.util.Scanner;
import java.util.ArrayList;

public class Manager {
	
	private ArrayList<Family>families=new ArrayList<>(); //-------> This arrayList to store families in it.
	
	
	public boolean addFamily(Family family) { //----------> This method to add a family in the arrayList of families.
		
		for (int i=0;i<families.size();i++) {
			
			if (families.get(i).getFamilyName()==family.getFamilyName()) {
				
				System.out.println("this family is already exists !\n"); //--------> If the family (we want to add) is already found in the arrayList of families 
				return false;                                           //--------> It will display this massage because we don't want to add it again.
			}
		}
		
		families.add(family); //------------------------------------> But if the family (we want to add) is not found in the arrayList of families
		System.out.println("Added family successfully !\n"); //----> It will successfully added family.
		return true;
	}
	
	
	public ArrayList<Family>getFamilies(){ //----------> Getter to return the list of families.
		
		return this.families;
	}
	
	
	public boolean updateFamily(String familyName, Family updatedFamily) { //---------> This method to update any information about the family we want update.
		
		Scanner in=new Scanner(System.in);
		String ID,name,gender,address,contactinfo,dateofD,causeofD,placeofD,role;
		int age,toenter;
		
		for (int i=0;i<families.size();i++) {
			
			if (families.get(i).getFamilyName().equalsIgnoreCase(familyName)) {
				
				int x=0,y=0;
				System.out.println("enter (1) to add martyr person for update family Or (0) to end added: \n");	//--------> Here we add all information for updated family.
				toenter=in.nextInt();
				
				while (toenter!=0) {
					
					System.out.println("enter informations about Martyr "+(x+1)+": \n");
					System.out.println("Id: ");
					ID=in.next(); 
					
					System.out.println("Name: ");
					name=in.next(); 
					
					System.out.println("Age: ");
					age=in.nextInt(); 
					
					System.out.println("Gender: ");
					gender=in.next();
					
					System.out.println("Address: ");
					address=in.next();
					
					System.out.println("ContactInfo: ");
					contactinfo=in.next(); 
					
					System.out.println("Date of Martyrdom: ");
					dateofD=in.next(); 
					
					System.out.println("Cause of death: ");
					causeofD=in.next(); 
					
					System.out.println("Place of death: ");
					placeofD=in.next();
					
					Martyr martyr = new Martyr(ID,name,age,gender,address,contactinfo,dateofD,causeofD,placeofD);
					
					System.out.println("What is his role in the family ?\n");
					role=in.next();
					
					try {
						
						if (role.equalsIgnoreCase("dad") || role.equalsIgnoreCase("mom")) {
						
							updatedFamily.addParent(martyr);
							updatedFamily.addMember(martyr, role);
						
						}else {
						
							updatedFamily.addMember(martyr, role);
						}
						
					} catch (InvalidParentsInFamily e) {
							
							System.out.println("Error: "+e.toString());
							
					}catch (ParentsNotIncludedException e) {
							
						System.out.println("Error: "+e.toString());
					}   
			
					x++;
					System.out.println("enter (1) to add another martyr person for update family Or (0) to end added: \n");
					toenter=in.nextInt();
				}
				
				System.out.println("enter (1) to add live person for update family Or (0) to end added: \n");
				toenter=in.nextInt();
				while (toenter!=0) {
					
					System.out.println("enter informations about liveperson "+(y+1)+": \n");
					System.out.println("Id: ");
					ID=in.next(); 
					
					System.out.println("Name: ");
					name=in.next(); 
					
					System.out.println("Age: ");
					age=in.nextInt(); 
					
					System.out.println("Gender: ");
					gender=in.next();
					
					System.out.println("Address: ");
					address=in.next();
					
					System.out.println("ContactInfo: ");
					contactinfo=in.next(); 
					
					LivePerson livePerson=new LivePerson(ID,name,age,gender,address,contactinfo);
					
					System.out.println("What is his role in the family ?\n");
					role=in.next();
					
					try {
						
						if (role.equalsIgnoreCase("dad") || role.equalsIgnoreCase("mom")) {
						
							updatedFamily.addParent(livePerson);
							updatedFamily.addMember(livePerson, role);
						
						}else {
						
							updatedFamily.addMember(livePerson, role);
						}
						
					} catch (InvalidParentsInFamily e) {
							
							System.out.println("Error: "+e.toString());
							
					}catch (ParentsNotIncludedException e) {
							
						System.out.println("Error: "+e.toString());
					}   
					
					
					y++;
					System.out.println("enter (1) to add another live person for update family Or (0) to end added: \n");
					toenter=in.nextInt();
				}
				
				families.get(i).getMembers().removeAll(families.get(i).getMembers());  
				families.get(i).getMembers().addAll(updatedFamily.getMembers()); //------------> If the family (we want to update) is already found in the arrayList of families
				families.get(i).getParents().removeAll(families.get(i).getParents()); //------> It will change information about this family to the information of the updatedFamily.
				families.get(i).getParents().addAll(updatedFamily.getParents());
				System.out.println("updated family successfully !\n");
				 
				return true;
			}
		}
		
		System.out.println("this family is not found to update it !\n"); //----------> But if the family (we want to update) is not found in the arrayList of families
																		//----------> It will display this massage because we cann't update not exist family.
		return false;               									
	}
	
	
	public boolean deleteFamily(String familyName) { //-----------> This method to delete a family with all his information in the arrayList of families.
		
		for (int i=0;i<families.size();i++) {
			
			if (families.get(i).getFamilyName().equalsIgnoreCase(familyName)) {
				
				families.remove(i);        
				System.out.println("deleted family successfully !\n"); //---------> If the family (we want to delete) is already found in the arrayList of families 
				return true;                                          //---------> It will delete the family from list.
			}
		}
		
		System.out.println("this family is not found to delete it !\n"); //----------> But if the family (we want to delete) is not found in the arrayList of families 
		return false;                                                   //----------> It will display this massage because we cann't delete not exist family.
	}
	
	
	public Family searchByName (String familyName) { //--------------> This method to search family by name in the arrayList of families and display it if we want.
		
		for (int i=0;i<families.size();i++) {
			
			if (families.get(i).getFamilyName().equalsIgnoreCase(familyName)) {
				
				System.out.println("search family successfully !\n"); //----------> If the family (we want to search) is already found in the arrayList of families 
				return families.get(i);                              //----------> It will return (return to display) the family from list.
			}
		}
		
		System.out.println("this family is not found to search it !\n"); //---------> But if the family (we want to search) is not found in the arrayList of families 
		return null;                                                    //---------> It will display this massage because we cann't search not exist family.
	}
	
	
	public Person searchPersonByID(String personID) { //-------------> This method to search person by ID in the arrayList of members of all families and display it if we want.
		
		for (int i=0;i<families.size();i++) {              
			
			for (int j=0;j<families.get(i).getMembers().size();j++) {
				
				if (families.get(i).getMembers().get(j).getID().equalsIgnoreCase(personID)) {
				
					System.out.println("search person successfully !\n"); //--------> If the person (we want to search) is already found in the arrayList of members 
					return families.get(i).getMembers().get(j);          //--------> It will return (return to display) the person from list.
				}
			}
		}
		System.out.println("this member is not found to search about it !\n"); //--------> But if the person (we want to search) is not found in the arrayList of members 
		return null;                                                          //--------> It will display this massage because we cann't search not exist person.
	}
	
	
	public int calculateTotalMartyrs() { //---------------> This method to calculate the total Martyrs of all families in arrayList of families.
		
		int totalMartyrs=0;
		ArrayList<Integer>list=new ArrayList<>();
		for (int i=0;i<families.size();i++) {                        
			                                                                
			list=calculateFamilyStatistics(families.get(i).getFamilyName()); //-------------> Here we call the calculateFamilyStatistics method and send the familyName to it. 
			totalMartyrs+=list.get(0);                                      //-------------> and store the returned value in new arrayList.
		}                                                                  //-------------> Store the value in index (0)-->(this index refers to number of martyrs in the family).
		System.out.println("calculate Total Martyrs successfully !\n");
		return totalMartyrs; //----------------------------------------------------------> Return the total to display it.
	}
	
	
	public int calculateTotalOrphans() { //------------------> This method to calculate the total Orphans of all families in arrayList of families.
		
		int totalOrphans=0;
		ArrayList<Integer>list=new ArrayList<>();
		
		for (int i=0;i<families.size();i++) {
			
			list=calculateFamilyStatistics(families.get(i).getFamilyName()); //---------------> Here we call the calculateFamilyStatistics method and send the familyName to it 
			totalOrphans+=list.get(1);                                      //---------------> and store the returned value in new arrayList.
		}                                                                  //---------------> Store the value in index (1)-->(this index refers to number of Orphans in the family).
		System.out.println("calculate Total Orphans successfully !\n");
		return totalOrphans; //------------------------------------------------------------> Return the total to display it.
	}
	
	
	public int calculateTotalLivePersons() { //-----------> This method to calculate the total LivePersons of all families in arrayList of families.
		
		int totalLivePersons=0;
		ArrayList<Integer>list=new ArrayList<>();
		
		for (int i=0;i<families.size();i++) {
			
			list=calculateFamilyStatistics(families.get(i).getFamilyName()); //-------------> Here we call the calculateFamilyStatistics method and send the familyName to it 
			totalLivePersons+=list.get(2);                                  //-------------> and store the returned value in new arrayList.
		}                                                                  //-------------> Store the value in index (1)-->(this index refers to number of LivePersons in the family).
		System.out.println("calculate Total LivePersons successfully !\n");
		return totalLivePersons; //------------------------------------------------------> Return the total to display it.
	}
	
	
	public ArrayList<Integer> calculateFamilyStatistics(String familyName) { //------------> This method to calculate the family statistics in one family by family name and return it like this --> [--,--,--].
		
		int sumOfMartyrs=0;
		int sumOforphans=0;
		int sumOflivePersons=0;
		ArrayList<Integer>familyStatistics=new ArrayList<>();
		
		for (int i=0;i<families.size();i++) {
			
			if (families.get(i).getFamilyName().equalsIgnoreCase(familyName)) {                          
				
				for (int j=0;j<families.get(i).getMembers().size();j++) { //----------------> This code to calculate the number of martyrs in one family.
					                                                                      
					if (families.get(i).getMembers().get(j) instanceof Martyr) { //--------> InstanceOf means this object(member) build in the martyr class or not.  
						                                                                      
						sumOfMartyrs++; //------------------------------------------------> and store the value in list.
					}
				}
				
				familyStatistics.add(sumOfMartyrs);
				
				int martyrsNo=0;
				for (int k=0;k<families.get(i).getParents().size();k++) { //-----------------------------> This code to calculate the number of orphans in one family.
					
					if (families.get(i).getParents().get(k) instanceof Martyr) { //---------------------> InstanceOf means this  object(parent) build in the martyr class or not.          
					
						martyrsNo++;
						if (martyrsNo>=2) {
							
							sumOforphans+=families.get(i).getMembers().size()-sumOfMartyrs; //---------> And store the value in list.
							break;
						}
					}
				}
				
				familyStatistics.add(sumOforphans);
				
				sumOflivePersons+=families.get(i).getMembers().size()-sumOfMartyrs; //----------------> This code to calculate the number of livePersons in one family.
				
				familyStatistics.add(sumOflivePersons); //------------------> And store the value in list.
				return familyStatistics; //--------------------------------> Return the list contain the number of martyrs,orphans,livePersons in one family to display it.
			}
		}
		
		System.out.println("this family is not found to calculate its statistics !\n"); //--------> But if the family we search it by name is not found in the arrayList of families
		return null;                                                                   //--------> It will display this massage because we cann't calculate statistics for not exist family.
	}
	
	
	public ArrayList<Integer> calculateGlobalStatistics() { //----------> This method to calculate the global statistics in all families in the list and return it like this --> [--,--,--].
		
		ArrayList<Integer>globalStatistics=new ArrayList<>();
		
		globalStatistics.add(calculateTotalMartyrs()); //-------------------> Here we call all calculate method (calculate martyrs, calculate orphans, calculate livePersons).
		globalStatistics.add(calculateTotalOrphans()); //------------------> And store values in the list.
		globalStatistics.add(calculateTotalLivePersons());
		
		System.out.println("\nGlobal Statistics [Martyrs , Orphans , Livepersons]: \n");
		return globalStatistics; //---------------------------------------> Return the list contain the number of martyrs,orphans,livePersons in all families to display it.
	}

	
	public String toString() { //---------------> This method to display the representation of the object(Manager).
		
		return "\nManager [families=" + families + "]\n";
	}
}