package collection_framework;

import java.util.Comparator;

public class FilterBasedOnEngineType implements Comparator<Bike>{

	@Override
	public int compare(Bike b1, Bike b2) {
		return b1.getEngineType().compareTo(b2.getEngineType());

	
	}

	
}
