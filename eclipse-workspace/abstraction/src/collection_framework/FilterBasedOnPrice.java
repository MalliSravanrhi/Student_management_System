package collection_framework;

import java.util.Comparator;

public class FilterBasedOnPrice implements Comparator<Bike> {

	@Override
	public int compare(Bike b1, Bike b2) {
		if(b1.getPrice()>b2.getPrice())
			return 1;
		else if(b1.getPrice()<b2.getPrice())
			return -1;
		else
			return 0;
	}

}
