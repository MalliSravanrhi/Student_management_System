package exceptionhandling;

import java.util.Arrays;
import java.util.List;

public class StreamFilterSort {
	public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 3, 7, 2, 8, 5, 11, 14, 9);

        // Stream API: filter out even numbers, sort them, and collect the result
        List<Integer> result = numbers.stream()
                .filter(n -> n % 2 != 0) // Filter odd numbers
                .sorted()               // Sort them
                .collect(Collectors.toList());

        // Print the resulting list
        System.out.println("Filtered and sorted list: " + result);
    }


}
