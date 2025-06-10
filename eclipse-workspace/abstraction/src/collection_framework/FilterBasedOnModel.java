package collection_framework;

import java.util.Comparator;

public class FilterBasedOnModel implements Comparator<Bike>{

	@Override
	public int compare(Bike b1, Bike b2) {
		return b1.getModel().compareTo(b2.getModel());
		
	}



}
