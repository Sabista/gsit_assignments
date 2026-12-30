package assignments;

/* Q5. Even or Odd
Write a Java program to take an integer as input and check whether it is even or odd using an if-else statement.
Input:
Enter a number: 17
Output:
17 is an odd number.    */

public class WeeklyAssgn_Q5EvenOdd {

	public static void main(String[] args) {
		
		
        int num = 17;
 		
		if(num % 2 == 0 )
			System.out.println("Number is Even Number");
		
		else
			System.out.println("Number is an Odd Number");

	}

}
