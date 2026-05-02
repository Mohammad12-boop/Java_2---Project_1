package project_Gaza_;

import java.util.ArrayList;

public interface Sortable { //---------------------> An interface to sort an arrayList of family by martyrs or orphans.
	
	public abstract ArrayList<Family>sortByMartyrs(ArrayList<Family> families); //-------------------> An abstract method to sort the list of family by martyrs.
	
	
	public abstract ArrayList<Family> sortByOrphans (ArrayList<Family> families); //----------------> An abstract method to sort the list of family by orphans.
}
