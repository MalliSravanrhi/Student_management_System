package javaPractice;

import java.util.Arrays;
import java.util.List;

public class StreamFilterSort2 {
	 public static void main(String[] args) {
	        List<Integer> numbers = Arrays.asList(10, 3, 7, 2, 8, 5, 11, 14, 9);

	        
	        List<Integer> result = numbers.stream()
	                .filter(n -> n % 2 != 0) 
	                .sorted()               
	                .collect(Collectors.toList());
	        System.out.print("Filtered and sorted list: " + result);
	       
	    }

}

