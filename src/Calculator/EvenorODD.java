package Calculator;
import java.util.Scanner;
public class EvenorODD {

	public static void main(String[] args) {

         Scanner sc = new Scanner (System.in);
        System.out.println("Enter a Number : ");
        double num = sc.nextDouble();
        
        
        if (num % 2 == 0 )
        	System.out.println("Even Number : ");
        else 
        	System.out.println("odd Number: ");
        sc.close();
   


	}

}
