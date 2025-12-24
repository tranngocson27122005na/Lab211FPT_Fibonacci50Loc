
package controller;

import java.util.Scanner;

public class Validation {
    
    private static final Scanner sc = new Scanner(System.in);
    
    public static int inputOfFibonacci(String prompt) {
//        String input;
        while (true) {            
            System.out.println(prompt);
            String input = sc.nextLine().trim();
            
             try {
                 int num = Integer.parseInt(input);
                 if(num >= 1) return num;
                 System.err.println("Position number, Input again: ");
          } catch (Exception e) {
                 System.err.println("Not is Number, Input Aagain: ");
          }
      }
        
    }
      
    
}
