package on.gensisAndDestructionOfNumber;

import java.util.Scanner;

public class NumberPalidrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		int rev=0;
		int save=n;
		while(n!=0) {
			int rem=n%10;
			rev=rev*10+rem;
			n/=10;
		}
		if(save==rev) {
			System.out.println("Palindrome");
		}

		else {
			System.out.println("not a palindrome");
		}
	}

}
