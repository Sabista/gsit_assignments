package assignments;

import java.util.Scanner;

/* Write a Java program that accepts two numbers and an operator from the user. Perform the calculation using switch case. Support addition (+), subtraction (-), multiplication (*), division (/), and modulus (%).
Expected Output:
Enter first number: 20
Enter second number: 6
Enter operator: %
Result: 2   */


public class Calculator_SwitchCase {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first number : ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter second number : ");
		int num2 = sc.nextInt();
		
		System.out.println("Enter an oprator to perform calculation : ");
		char op = sc.next().charAt(0);
		
		
		
		
		switch(op)
		{
		case '+' : System.out.println("Sum result is : "+ (num1 + num2));  break;
		
		case '-' : System.out.println("Subtract result is : " +(num1 - num2));  break;
		
		case '/' : System.out.println("Division result is : " +(num1 / num2 ));  break;
		
		case '*' : System.out.println("Multiplication result is : " +(num1 * num2));  break;
		
		case '%' : System.out.println("Modulus result is : " +(num1 % num2));  break;
		
		
		}
		
		
		

	}

}
