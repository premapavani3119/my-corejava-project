package Package2class;
//when you are working with int we are suppose take only integer values only
//but when we are working with string input we can take any sequence character as input.. eg: & ,$ etc.
// it  add 2 inputs.
/*Enter a value: 
%
Enter b value: 
$*
concanate :%$*  */


import java.util.Scanner;

public class Practice {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a value: ");
		String a = sc.next();
		System.out.println("Enter b value: ");
		String  b = sc.next();
		String c = a+ b;
		System.out.println("concanate :" +c);
		
		System.out.println("Enter a value: ");
		int a1 = sc.nextInt();
		System.out.println("Enter b value: ");
		int b1 = sc.nextInt();
		int c1 = a1+ b1;
		System.out.println("sum of digits :" +c1);
		//when we are trying  to  work 2 different datatype values it give below exception.
		//Exception in thread "main" java.util.InputMismatchException
		
		
	}
	
	

}
