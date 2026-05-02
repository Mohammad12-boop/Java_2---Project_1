package project_Gaza_;

import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.io.PrintWriter;
import java.util.NoSuchElementException;

public class Driver {
	public static void main(String[] args) {
		
		Scanner in=new Scanner(System.in);
		
		System.out.println("Enter your Choice : ");
		
		System.out.println("(1) take the information from your text file & print the information in a text file."); //-----> Here we leave the user decide what he want(read from file Or read from console).
		System.out.println("(2) you want to enter the information & print the information in a console.");
		
		int c=in.nextInt();
		
		switch(c) {
		
		case 1 : //-------------------------> If the user choose (1) it will start read from file.
			
			//Create a manager:
			Manager manager=new Manager();
			
			try {
				
				File file=new File("textFileInput.txt"); //---------> Here we declare a file with name(textFileInput) to read from it.
				Scanner sc=new Scanner(file); //-----> This to read the file.           
				
				while (sc.hasNextLine()) { //------> If the line can be read and indicates on a new family continue the loop.
					
					Family family=new Family(sc.next()); //--------> Create a family and read the name of it.
					
					int dad=0;
					int mom=0;
						
						while (sc.hasNextLine()) { //-------> If the line can be read and indicates on a new person continue the loop.
							
							String o=sc.next();
							
							if (o.equalsIgnoreCase("Martyr")) { //--------> If the person is Martyr it will take the information like this.
								
								String id=sc.next();
								String name=sc.next();
								int age=sc.nextInt();
								String gender=sc.next();
								String address=sc.next();
								String contactInfo=sc.next();
								String dateOfDeath=sc.next();
								String causeOfdeath=sc.next();
								String placeOfDeath=sc.next();
								Martyr martyr = new Martyr(id,name,age,gender,address,contactInfo,dateOfDeath,causeOfdeath,placeOfDeath);
								String role=sc.next();
								
								try { //---------> Here we solution my custom exception when it thrown.
									
									if (role.equalsIgnoreCase("dad") || role.equalsIgnoreCase("mom")) {
										
										if (role.equalsIgnoreCase("dad") && dad<1) {
											
											family.addParent(martyr);
											family.addMember(martyr, role);
											dad++;
											
										}else if(role.equalsIgnoreCase("mom") && mom<1) { //----------> When it read the role it will check if it's dad or mom and list of parents size is not 2 it will add it .
											
											family.addParent(martyr);
											family.addMember(martyr, role);
											mom++;
											
										}else {
											
											System.out.println("you already added a "+role+" !\n"); //------> But if the list of parents size is 2 it will display this message.
										}
										
									
									}else {
									
										family.addMember(martyr, role); //-----------> If the role is son or daughter it will add in list of members.
									}
									
								} catch (InvalidParentsInFamily e) {
										
										System.out.println("Error: "+e.toString()+"\n"); //--------> This my custom exception for the parents (parents list must be containing just 2 parents.
										
								}catch (ParentsNotIncludedException e) {
										
									System.out.println("Error: "+e.toString()+"\n"); //------------> This my custom exception for the members (members it will not added before added the parents.
								}
								
							}else if (o.equalsIgnoreCase("Liveperson")) { //-------> But if the person is LivePerson it will take the information like this.
								
								String id=sc.next();
								String name=sc.next();
								int age=sc.nextInt();
								String gender=sc.next();
								String address=sc.next();
								String contactInfo=sc.next();
								LivePerson livePerson=new LivePerson(id,name,age,gender,address,contactInfo);
								String role=sc.next();
								
								try { //--------------> Here we solution my custom exception when it thrown.
									
									if (role.equalsIgnoreCase("dad") || role.equalsIgnoreCase("mom")) {
									
										if (role.equalsIgnoreCase("dad") && dad<1) {
											
											family.addParent(livePerson);
											family.addMember(livePerson, role);
											dad++;
										}else if(role.equalsIgnoreCase("mom") && mom<1) { //--------> When it read the role it will check if it's dad or mom and list of parents size is not 2 it will add it .
											
											family.addParent(livePerson);
											family.addMember(livePerson, role);
											mom++;
											
										}else {
											
											System.out.println("you already added a "+role+" !\n"); //-----> But if the list of parents size is 2 it will display this message.
										}
									
									}else {
									
										family.addMember(livePerson, role); //-----> If the role is son or daughter it will add in list of members.
									}
									
								} catch (InvalidParentsInFamily e) {
										
										System.out.println("Error: "+e.toString()+"\n"); //-------> This my custom exception for the parents (parents list must be containing just 2 parents.
										
								}catch (ParentsNotIncludedException e) {
										
									System.out.println("Error: "+e.toString()+"\n"); //-----------> This my custom exception for the members (members it will not added before added the parents.
								}
								
							}else {
								
								break; //------> Here if the next line is not martyr or liveperson it will be a new family so it will go out the loop.
							}
						}
						
					manager.addFamily(family); //-----> Add a family to the list.
				}
				
				sc.close(); //------> close the reading file.
				
			}catch (IOException ex){
				
				System.out.println(ex); //--------> This exception for the file if exist any problem in the file it will display a message.
				
			}catch (NoSuchElementException e) {
				
				System.out.println(e); //---------> This exception for the elements if exist a empty line (no such elements in it) i will display a message.
			}

		displayMainMenu(); //--------> Invoke a method which it display a main menu.
		int op=in.nextInt(); //------> Store the choice.
			
		
		while (op!=0) { //-----> If the choice is not 0 it will continue the loop.
			
			options(op,manager);
			
			displayMainMenu();
			op=in.nextInt();
			
		}
		
		System.out.println("\n\tGood Bye :)"); //------> But if it is 0 it will go out the loop and display this message (good bye).
		
		break;	
			
		case 2 : //---------> But if the user decide to read from console (2) it will start it.
			
			//Create a manager:
			manager=new Manager();
			displayMainMenu(); //--------> Invoke a method which it display a main menu.
			
			op=in.nextInt(); //----------> Store the choice.
			
			while (op!=0) { //------> If the choice is not 0 it will continue the loop.
				
				options(op,manager);

				displayMainMenu();
				op=in.nextInt();
				
			}
			
			System.out.println("\n\tGood Bye :)"); //-------> But if it is 0 it will go out the loop and display this message (good bye).
			
			break;
		
		//If you are enter number out of 1-2 it will display message.
		default :
			
			System.out.println("Invalid choice !\n");
			break;
		}
		
		in.close(); //-----> close the Scanner.
	}
	
	
	public static void displayMainMenu() { //------------> This method to display a main menu.
		
		System.out.println("\nChoose your option from menu: \n");
		System.out.println("(1) Create a new family and add parents before members of this new family."); //<---------| (1)
		System.out.println("(2) Display Global or Family Statistics."); //<-------------------------------------------| (2)
		System.out.println("(3) Delete a family or member or parent."); //<-------------------------------------------| (3)
		System.out.println("(4) Search family by name.");//<----------------------------------------------------------| (4)
		System.out.println("(5) Search person by ID.");//<------------------------------------------------------------| (5)
		System.out.println("(6) Compare two families.");//<-----------------------------------------------------------| (6)
		System.out.println("(7) Update family.");//<------------------------------------------------------------------| (7)
		System.out.println("(8) Display all information of all families.");//<----------------------------------------| (8)
		System.out.println("(9) Copy an object of type Martyr, Liveperson, Family");//<-------------------------------| (9)
		System.out.println("(0) Exit.");//<---------------------------------------------------------------------------| (0) Exit the program.
	}
	
	
	public static void options(int op,Manager manager) { //---------> This method for the choices that the user choose.
		
		Scanner in=new Scanner(System.in);
		
			switch (op) {
			
			case 1: 
				
				//Create a new family with parents and members.
				manager.addFamily(createFamily()); //--------------------------------------------> Invoke the create a new family and add it to the list.
				System.out.println("Create family and added to the list successfully !\n");
				break;
					
			case 2: 
				
				//Display the statistics that what user chose.
				System.out.println("What you want to display his Statistics ?\n");
				System.out.println("(1) Global Statistics."); //<---------------------| (1).
				System.out.println("(2) Family Statistics.");//<----------------------| (2).
				int sOp=in.nextInt();
				
				switch (sOp) {
				
				case 1: 
					
					//Display Global Statistics:
					System.out.println(manager.calculateGlobalStatistics()); //------> Invoke the calculateGlobalStatistics method and display it.
					break;
					
				case 2: 
					
					//Display Family Statistics:
					System.out.println("Enter family name to display his statistics: \n"); //-------> Take the family name whose the user entered to display.
					String nameS=in.next();
					System.out.println("\nFamily Statistics ("+nameS+") [Martyrs , Orphans , Livepersons]:");
					System.out.println(manager.calculateFamilyStatistics(nameS)); //----------------------------> And invoke the calculateFamilyStatistics method and display it. 
					break;
				
				//If you are enter number out of 1-2 it will display message and continue choose from main menu. 
				default:
					
					System.out.println("Invalid choice to display Statistics !\n");
					break;
				}
				
				break;
	
			case 3: 
				
				//Delete thing that the user chose it to delete.
				System.out.println("\nWhat you want to delete?\n");
				System.out.println("(1) Delete a family."); //<-------------------------------------| (1).
				System.out.println("(2) Delete a member by Id from a specific family.");//<---------| (2).
				System.out.println("(3) Delete a parent by Id from a specific family.");//<---------| (3).
				
				int dOp=in.nextInt();
				
				switch(dOp) {
				
				case 1: 
					
					//Delete a family:
					System.out.println("Enter family name to delete his all informations: \n"); //----> Take the family name whose the user entered to delete.
					manager.deleteFamily(in.next()); //-----------> And invoke the deleteFamily method.
					break;
					
				case 2:
					
					//Delete a member:
					System.out.println("Enter member Id to delete a member: \n"); //----> Take the member Id whose the user entered to delete.
					String id=in.next();
					boolean on=false;
					for (int i=0;i<manager.getFamilies().size();i++) { //---------------------> It will check if the member is found or not in the list.
							
						for (int j=0;j<manager.getFamilies().get(i).getMembers().size();j++) {
								
							if (manager.getFamilies().get(i).getMembers().get(j).getID().equalsIgnoreCase(id)) {
									
								on=true;
								manager.getFamilies().get(i).removeMember(manager.getFamilies().get(i).getMembers().get(j)); //----> And invoke the removeMember method to delete a member.
							}
						}
					}
						
					if (on==false) {
							
						System.out.println("a member not exist to delete !\n"); //---------> But if the member is not found in the list it will display a message.
					}
						
					break;
					
				case 3:
					
					//Delete a parent:
					System.out.println("Enter parent Id to delete a parent: \n");  //----> Take the parent Id whose the user entered to delete.
					id=in.next();
					on=false;
					for (int i=0;i<manager.getFamilies().size();i++) { //---------------------> It will check if the parent is found or not in the list.
							
						for (int j=0;j<manager.getFamilies().get(i).getParents().size();j++) {
								
							if (manager.getFamilies().get(i).getParents().get(j).getID().equalsIgnoreCase(id)) {
									
								on=true;
								manager.getFamilies().get(i).removeParent(manager.getFamilies().get(i).getParents().get(j)); //----> And invoke the removeParent method to delete a member.
							}
						}
					}
						
					if (on==false) {
							
						System.out.println("a parent not exist to delete !\n"); //---------> But if the parent is not found in the list it will display a message.
					}
						
					break;
					
				//If you are enter number out of 1-3 it will display message and continue choose from main menu. 
				default :
						
					System.out.println("Invalid choice to delete !\n");
					break;
				}
					
				break;
				
			case 4: 
				
				//Search family by name:
				System.out.println("Enter family name to search: \n"); //----> Take the family name whose the user entered to search.
				System.out.println(manager.searchByName(in.next())); //-----> And invoke the searchByName method to search and display it.
				break;
				
			case 5: 
				
				//Search person by ID:
				System.out.println("Enter person ID to search: \n"); //---------> Take the person ID whose the user entered to search.
				System.out.println(manager.searchPersonByID(in.next())); //----> And invoke the searchPersonByID method to search and display it.
				break;
				
			case 6: 

				//compare two families:
				System.out.println("Enter the two different families to compare: \n"); //----> Take the two families name whose the user entered to compare between each other.
				System.out.println("family 1: \n");
				Family f1=manager.searchByName(in.next()); //-------> Family 1.
				System.out.println("family 2: \n");
				Family f2=manager.searchByName(in.next()); //-------> Family 2.
				System.out.println(f1.equals(f2)); //-------> Invoke the equals method to compare two families according number of martyrs.
				break;                            //-------> If same number of martyrs return true if not return false.

			case 7: 

				//Update family:
				System.out.println("Enter family name you want to update it: \n"); //----> Take the family name whose the user entered to update.
				String upname=in.next();
				
				Family updatedfamily = new Family(upname); //------> Create an object of family it is update family.
					
				manager.updateFamily(upname, updatedfamily); //--------> Invoke the updateFamily method to update the family.
				break;
				
			case 8: 
				
				//Print the list after sorting by martyrs that the user chose what he like to Print.
				System.out.println("(1) Print into the Console."); //<----------------| (1)
				System.out.println("(2) Print into the File."); //<-------------------| (2)
				System.out.println("(3) Print into both (Console and File)."); //<----| (3)
				int pOp=in.nextInt();
				
				switch(pOp) {
				
				case 1:
					
					
					ArrayList <Family> listSortFamilies=manager.getFamilies().get(0).sortByMartyrs(manager.getFamilies()); //-----> Invoke the sorting method and store it in new list.
					printIntoConsole(listSortFamilies); //-----> Invoke the printIntoConsole method.
					break;
					
				case 2:
					
					listSortFamilies=manager.getFamilies().get(0).sortByMartyrs(manager.getFamilies()); //------> Invoke the sorting method and store it in new list.
					printIntoFile(listSortFamilies); //-------> Invoke the printIntoFile method.
					break;
					
				case 3:
					
					listSortFamilies=manager.getFamilies().get(0).sortByMartyrs(manager.getFamilies()); //-------> Invoke the sorting method and store it in new list.
					printIntoConsole(listSortFamilies); //-------> Invoke the printIntoConsole method.
					printIntoFile(listSortFamilies); //----------> Invoke the printIntoFile method.
					break;
					
				//If you are enter number out of 1-3 it will display message and continue choose from main menu. 
				default:
					
					System.out.println("Invalid choice to print !\n");
					break;
				}
				
				break;
				
			case 9: 
				
				//copy an object that the user chose what he want to copy.
				System.out.println("\nWhat you want to copy?\n");
				System.out.println("(1) Copy a family."); //<-------------| (1).
				System.out.println("(2) Copy a martyr."); //<-------------| (2).
				System.out.println("(3) Copy a liveperson."); //<---------| (3).
				int cOp=in.nextInt();
				
				
				switch(cOp) {
					
				case 1:
						
					//Copy a family object.
					System.out.println("Enter family name to copy it: \n"); //------> Take the family name whose the user entered to copy.
					String cf=in.next();
					
					for (int i=0;i<manager.getFamilies().size();i++) { //---------------------> It will check if the family is found or not in the list. 
							
						if (manager.getFamilies().get(i).getFamilyName().equalsIgnoreCase(cf)) {
								
							
							Family copyFamily=(Family)manager.getFamilies().get(i).clone(); //-----> Create a copy family and invoke the clone method to copy an object(Family).
							manager.getFamilies().add(copyFamily); //---------> Add the copy family to the list of families.
							System.out.println("copy family successfully");
							break;
						}
					}
						
					System.out.println(manager.toString()); //--------> Display the list after add the copy family.
					break;
						
				case 2:
						
					//Copy a martyr object.
					System.out.println("Enter martyr ID to copy it: \n"); //------> Take the martyr ID whose the user entered to copy.
					String id=in.next();
					 
					for (int i=0;i<manager.getFamilies().size();i++) { //---------------------> It will check if the member is found or not in the list and it's a martyr or not. 
							
						for (int j=0;j<manager.getFamilies().get(i).getMembers().size();j++) {
								
							if (manager.getFamilies().get(i).getMembers().get(j) instanceof Martyr && manager.getFamilies().get(i).getMembers().get(j).getID().equalsIgnoreCase(id)) {
									
								
								Martyr copyMartyr=(Martyr)manager.getFamilies().get(i).getMembers().get(j).clone(); //-----> Create a copy martyr and invoke the clone method to copy an object(Martyr).
								manager.getFamilies().get(i).getMembers().add(copyMartyr); //---------> Add the copy martyr to the list of members.
								System.out.println("copy martyr successfully");
								break;
							}
						}
					}
						
					break;
						
				case 3:
						
					//Copy a livePerson object.
					System.out.println("Enter liveperson Id to copy it: \n"); //------> Take the livePerson ID whose the user entered to copy.
					id=in.next();
					 
					for (int i=0;i<manager.getFamilies().size();i++) { //---------------------> It will check if the member is found or not in the list and it's a livePerson or not. 
							
						for (int j=0;j<manager.getFamilies().get(i).getMembers().size();j++) {
								
							if (manager.getFamilies().get(i).getMembers().get(j) instanceof LivePerson && manager.getFamilies().get(i).getMembers().get(j).getID().equalsIgnoreCase(id)) {
									
								
								LivePerson copyLiveperson=(LivePerson)manager.getFamilies().get(i).getMembers().get(j).clone(); //-----> Create a copy livePerson and invoke the clone method to copy an object(LivePerson).
								manager.getFamilies().get(i).getMembers().add(copyLiveperson); //---------> Add the copy livePerson to the list of members.
								System.out.println("copy liveperson successfully");
								break;
							}
						}
					}
						
					break;
				
				//If you are enter number out of 1-3 it will display message and continue choose from main menu. 
				default:
						
					System.out.println("Invalid choice to copy !\n");
					break;
				}
			
				
				break;
				
			//If you are enter number out of 0-9 it will display message and continue choose from main menu. 
			default : 
				
				System.out.println("invalid choice !\n");
				break;
			}
	}
	
	
	public static Family createFamily() { //-----------> This method for create a new family with parents and members.
		
		Scanner in=new Scanner(System.in);
		
		System.out.println("\nEnter a family name to create: "); //------> Take a family name whose the user entered to create.
		String familyName=in.next();
		Family family = new Family(familyName); //-----> Create a family.
		
		int toenter,age,k=0,j=0,dad=0,mom=0;
		String ID, name, gender, address, contactinfo, dateofD, causeofD, placeofD, role;
		
		System.out.println("enter (1) to add martyr person for family ("+family.getFamilyName()+") Or (0) to end added: \n"); //-----> Here if you want add a martyr person enter (1) if not enter (0).
		toenter=in.nextInt();
		
		while (toenter!=0) { //---------> This loop for what you entered if (1) its continue the loop and add a martyr person but if (0) its go out the loop.
			
			                                                       
			System.out.println("enter informations about Martyr "+(k+1)+": \n"); //--------> Here we enter all informations about a martyr person:
			
			System.out.println("Id: "); //<----------------------------------------------| ID.
			ID=in.next(); 
			
			System.out.println("Name: "); //<--------------------------------------------| Name.
			name=in.next(); 
			
			System.out.println("Age: "); //<---------------------------------------------| Age.
			age=in.nextInt(); 
					
			System.out.println("Gender: "); //<------------------------------------------| Gender.
			gender=in.next();
			
			System.out.println("Address: "); //<-----------------------------------------| Address.
			address=in.next();
			
			System.out.println("ContactInfo: "); //<-------------------------------------| ContactInfo.
			contactinfo=in.next(); 
			
			System.out.println("Date of Martyrdom: "); //<-------------------------------| Date of Martyrdom.
			dateofD=in.next(); 
			
			System.out.println("Cause of death: "); //<----------------------------------| Cause of death.
			causeofD=in.next(); 
			
			System.out.println("Place of death: "); //<----------------------------------| Place of death.
			placeofD=in.next();
			
			Martyr martyr = new Martyr(ID,name,age,gender,address,contactinfo,dateofD,causeofD,placeofD); //------> Create Martyrs with all previous informations.
			
			System.out.println("What is his role in the family ?\n"); //---------> Here we enter the role in family of a martyr person.
			role=in.next();
			
			try { //-------> Here we solution my custom exception when it thrown.
				
				if (role.equalsIgnoreCase("dad") || role.equalsIgnoreCase("mom")) {
				
					if (role.equalsIgnoreCase("dad") && dad<1) {
						
						family.addParent(martyr);
						family.addMember(martyr, role);
						dad++;
						
					}else if(role.equalsIgnoreCase("mom") && mom<1) { //---------> When it read the role it will check if it's dad or mom and list of parents size is not 2 it will add it .
						
						family.addParent(martyr);
						family.addMember(martyr, role);
						mom++;
						
					}else {
						
						System.out.println("you already added a "+role+" !\n"); //------> But if the list of parents size is 2 it will display this message.
					}
				
				}else {
				
					family.addMember(martyr, role); //-------> If the role is son or daughter it will add in list of members.
				}
				
			} catch (InvalidParentsInFamily e) {
					
					System.out.println("Error: "+e.toString()); //-------> This my custom exception for the parents (parents list must be containing just 2 parents.
					
			}catch (ParentsNotIncludedException e) {
					
				System.out.println("Error: "+e.toString()); //-----------> This my custom exception for the members (members it will not added before added the parents.
			}
			
			                                        
			k++;               
			System.out.println("enter (1) to add another martyr person for family ("+family.getFamilyName()+") Or (0) to end added: \n"); //-------> Here if you want to add another martyr person or not.
			toenter=in.nextInt();
		}
		
		System.out.println("enter (1) to add live person for family ("+family.getFamilyName()+") Or (0) to end added: \n"); //------> Here if you want to add another family or not.
		toenter=in.nextInt();
		
		while (toenter!=0) { //--------> This loop for what you entered if (1) its continue the loop and add a live person but if (0) its go out the loop.
			
			                                            
			System.out.println("enter informations about liveperson "+(j+1)+": \n"); //--------> Here we enter all informations about a live person:
			
			System.out.println("Id: "); //<----------------------------------------------| ID.
			ID=in.next(); 
			
			System.out.println("Name: "); //<--------------------------------------------| Name.
			name=in.next(); 
			
			System.out.println("Age: "); //<---------------------------------------------| Age.
			age=in.nextInt(); 
			
			System.out.println("Gender: "); //<----------------------------------------- | Gender.
			gender=in.next();
			
			System.out.println("Address: "); //<-----------------------------------------| Address.
			address=in.next();
			
			System.out.println("ContactInfo: "); //<-------------------------------------| ContactInfo.
			contactinfo=in.next(); 
			
			LivePerson livePerson=new LivePerson(ID,name,age,gender,address,contactinfo); //-------> Create LivePerson with all previous informations.
			
			System.out.println("What is his role in the family ?\n"); //---------> Here we enter the role in family of a live person.
			role=in.next();
			
			try { //--------> Here we solution my custom exception when it thrown.
				
				if (role.equalsIgnoreCase("dad") || role.equalsIgnoreCase("mom")) {
				
					if (role.equalsIgnoreCase("dad") && dad<1) {
						
						family.addParent(livePerson);
						family.addMember(livePerson, role);
						dad++;
						
					}else if(role.equalsIgnoreCase("mom") && mom<1) { //--------> When it read the role it will check if it's dad or mom and list of parents size is not 2 it will add it .
						
						family.addParent(livePerson);
						family.addMember(livePerson, role);
						mom++;
						
					}else {
						
						System.out.println("you already added a "+role+" !\n"); //--------> But if the list of parents size is 2 it will display this message.
					}
				
				}else {
				
					family.addMember(livePerson, role); //--------> If the role is son or daughter it will add in list of members.
				}
				
			} catch (InvalidParentsInFamily e) {
					
					System.out.println("Error: "+e.toString()); //------> This my custom exception for the parents (parents list must be containing just 2 parents.
					
			}catch (ParentsNotIncludedException e) {
					
				System.out.println("Error: "+e.toString()); //----------> This my custom exception for the members (members it will not added before added the parents.
			}           
																		
			j++;
			System.out.println("enter (1) to add another live person for family ("+family.getFamilyName()+") Or (0) to end added: \n"); //------> Here if you want to add another live person or not.
			toenter=in.nextInt();
		}
		
		return family; //---------> Return a new family created.
	}
	
	
	public static void printIntoConsole(ArrayList <Family> listSortFamilies) { //---------> This method to print the list in the console after sorting it by martyrs.
		
		for (int i=0;i<listSortFamilies.size();i++) {
			
			int NoMartyrs=0;
			for (int x=0;x<listSortFamilies.get(i).getMembers().size();x++) {
				
				if (listSortFamilies.get(i).getMembers().get(x) instanceof Martyr) { //--------> Here we calculate the number of martyrs in every family in the list after sorting by martyrs.
					
					NoMartyrs++;
				}
				
			}
			
			System.out.println("Family "+(i+1)+"("+listSortFamilies.get(i).getFamilyName()+"): number of martyrs ("+NoMartyrs+")"); //------> Print in console a family name and its number of martyrs.
			System.out.println(".........................");
			System.out.println("Parents: ");
			for (int x=0;x<listSortFamilies.get(i).getParents().size();x++) {
				
				System.out.print(listSortFamilies.get(i).getParents().get(x).getName()+", "); //---------> Print in console parents name.
			}
			
			System.out.println("\nMembers: ");
			for (int x=0;x<listSortFamilies.get(i).getMembers().size();x++) {
				
				System.out.print(listSortFamilies.get(i).getMembers().get(x).getName()+", "); //---------> Print in console members name.
			}
			System.out.println("\n-----------------------------------------------------\n");
		}
	}
	
	
	public static void printIntoFile(ArrayList <Family> listSortFamilies) { //---------> This method to print the list in the file after sorting it by martyrs.
		
		try { //-------> Here we solution an exception of file when it exists.
			
			File file=new File("textFileOutput.txt"); //---------> Here we declare a file with name(textFileOutput) to read from it.
			if (file.exists()) { //--------> Here we check if the file is already exists or not.
				
				System.out.println("File already exists\n");
			}
			
			PrintWriter output=new PrintWriter(file); //------> This to write in file.
			
			for (int i=0;i<listSortFamilies.size();i++) {
				
				int NoMartyrs=0;
				for (int x=0;x<listSortFamilies.get(i).getMembers().size();x++) {
					
					if (listSortFamilies.get(i).getMembers().get(x) instanceof Martyr) { //--------> Here we calculate the number of martyrs in every family in the list after sorting by martyrs.
						
						NoMartyrs++;
					}
					
				}
				
				output.println("Family "+(i+1)+"("+listSortFamilies.get(i).getFamilyName()+"): number of martyrs ("+NoMartyrs+")"); //------> Print in file a family name and its number of martyrs.
				output.println(".........................");
				output.println("Parents: ");
				for (int x=0;x<listSortFamilies.get(i).getParents().size();x++) {
					
					output.print(listSortFamilies.get(i).getParents().get(x).getName()+", "); //---------> Print in file parents name.
				}
				
				output.println("\nMembers: ");
				for (int x=0;x<listSortFamilies.get(i).getMembers().size();x++) {
					
					output.print(listSortFamilies.get(i).getMembers().get(x).getName()+", "); //---------> Print in file members name.
				}
				
				output.println("\n-----------------------------------------------------------\n");
			}
			
			System.out.println("Print into a file successfully");
			output.close(); //------> Close the PrintWriter.
			
		}catch(IOException ex) {
			
			System.out.println(ex); //------> This exception for the file.
		}
	}
}
