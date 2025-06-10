package collection_framework;

import java.util.Comparator;

public class FilterBasedOnBrand implements Comparator<Bike>
{

	@Override
	public int compare(Bike b1, Bike b2) {
		return b1.getBrand().compareTo(b2.getBrand());
	}


}
