package assignments;

/* Q6. Largest of Three Numbers
Write a Java program to take three integers as input and find the largest number using if-else statements. If two or more numbers are equal and share the largest value, display that value as the largest.
Input:
Enter first number: 25
Enter second number: 48
Enter third number: 36
Output:
Largest number: 48

*/

public class WeeklyAssgn_Q6LargestOfThree {

	public static void main(String[] args) {
	
		int num1 = 25;
		int num2 = 48;
		int num3 = 36;
		
		if(num1 >= num2  && num1 >= num3)
			System.out.println("largest value is : " +num1);
		
		else if(num2 >= num1 && num2 >= num3)
			
		System.out.println("largest number is : " + num2);
		
		else 
			System.out.println("largest number is : " + num3);

	}

}
