package Calculator;

import java.util.Scanner;

public class STUDENTSMARKS {

	public static void main(String[] args) {

		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter marks (0-100) : ");
		int marks = sc.nextInt();
		
		if (marks < 0 || marks > 100) {
			System.out.println("invalid marks");
				}
		else if (marks >90) {
			
			System.out.println("Grade A ");
		}
		else if (marks > 75) {
			System.out.println("Grade B");
			
		}
		else if (marks > 50) {
			System.out.println("Grade C");
		}
		else if (marks > 35) {
			System.out.println("Grade D");
			
		}
		else {
			System.out.println("Grade Fail");
			sc.close();
			
		}
			
		
		
		
		
		
		
	}

}
