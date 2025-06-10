package com.demo;

@FunctionalInterface
interface MathOperation {
   
    int operate(int a, int b);

   
    default void describe() {
        
    }
}

public class MathOperation {
    public static void main(String[] args) {
        
        MathOperation addition = (a, b) -> a + b;
        MathOperation multiplication = (a, b) -> a * b;

        
        performOperation(addition, 8, 3);
        performOperation(multiplication, 8, 3);
    }

    private static void performOperation(MathOperation operation, int a, int b) {
        operation.describe();  
        int result = operation.operate(a, b);
        System.out.println("Result: " + result);
    }
}
