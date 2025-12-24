
package view;

import java.util.List;

public class FibonacciView {
    
    public void displayFibonacci(List<Long> list) {
        System.out.println("Fibonacci: ");
        
        for (Long num : list) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    
     public void displayFibonacci(long[] arr) {
        System.out.println("Fibonacci: ");
        for (long num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    
     // Chung 
    public void displayEnd() {
        System.out.println("\n =====End====");
    }
    
}
