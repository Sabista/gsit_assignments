package assignments;

/*  Q4. Positive, Negative or Zero
Write a Java program to take an integer as input and check whether the number is positive, negative, or zero using if-else statements.
Input:
Enter a number: -12
Output:
The number is negative    */


public class WeeklyAssgn_Q4PosNegZero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 7;
		
		if(num > 0 )
			System.out.println("Number is Positive");
		
		else if(num < 0 )
			System.out.println("Number is Negative");
		else
			System.out.println("Number is Zero");

	}

}
