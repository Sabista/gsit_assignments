package assignments;

/* Q4. Find Greatest Common Divisor (GCD)
Write a Java program to accept two numbers from the user and find their Greatest Common Divisor (GCD) using a loop.
Expected Output:
Enter first number: 24
Enter second number: 36
GCD = 12
*/

public class Program_GCD {

	public static void main(String[] args) {
		
		int num1 = 24;
		int num2 = 36;
		int gcd = 1;
		int count = 1;
		
		while(count<=num1)
		{
			if(num1%count==0 && num2%count==0 )
				gcd = count;
			count++;
		}
		
		System.out.println(gcd);

		
		
	}

}
