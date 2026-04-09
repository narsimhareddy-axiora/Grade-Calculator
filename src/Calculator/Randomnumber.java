package Calculator;

import java.util.Scanner;

public class Randomnumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double secret = (double)(Math.random() * 10) + 1;
        double guess;
        System.out.println("Guess a number 1 and 10 : ");
        
        do {
        	guess = sc.nextDouble();
        	
        	 if (guess > secret) {
                 System.out.println("Too High!");
             }
             else if (guess < secret) {
                 System.out.println("Too Low!");
             }

         } while (guess != secret);

         System.out.println("Correct! Number was: " + secret);
         sc.close();
     }
        	
        	
    

	}


