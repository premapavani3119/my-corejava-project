import java.util.Scanner;
//even or odd check conditions
/*A number divided by 2 and multiply by 2  gives same number  that is the even number.
 * (num & 1 =0) ... it checks last bit of number)The last bit of even number is always 0
 * (num | 1 = 0) OR operator with 1 gives same number it leads to odd number.
 */

public class Operators2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int num = sc.nextInt();
		String s = ((num / 2) * 2 == num) ? "even" : "odd";
		System.out.println(s);
		
		System.out.println("***************");
		
		System.out.println("Enter the marks:");
		int marks = sc.nextInt();
		String result = (marks >= 90) ? "gradeA"
				: (marks >= 80 && marks <= 89) ? "gradeB"
						: (marks >= 70 && marks <= 79) ? "gradec" 
						:(marks >= 60 && marks <= 69) ? "graded" 
								: "fail";
		System.out.println(result);

	}

}
