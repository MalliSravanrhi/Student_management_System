package standard_programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LambdaExpressionExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,0);
		List<Integer> evennumbers = numbers.stream()
		.filter(n-> n % 2 == 0)
		.collect(Collectors.toList());
//		 List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//	        
//	        // Lambda expression to filter even numbers
//	        List<Integer> evenNumbers = numbers.stream()
//	                .filter(n -> n % 2 == 0)  // This is the lambda
//	                .collect(Collectors.toList());
		System.out.println("Original numbers: " + numbers);
        System.out.println("Even numbers: " + evennumbers);
		

	}

}
