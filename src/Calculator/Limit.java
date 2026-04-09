package Calculator;

import java.util.Scanner;

public class Limit {

	public static void main(String[] args) {
      
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Limit :");
		
		double n = sc.nextDouble();
		
		for (double i=1; i<=n; i++) {
		
			if (i % 2 == 0)
				System.out.println(i);
		}
				
           sc.close();
    
    
    
		}
	}
	

