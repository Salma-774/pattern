package on.gensisAndDestructionOfNumber;

import java.util.Scanner;

public class Digit_ofNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		while(n!=0) {
			int rem=n%10;
			n/=10;
			System.out.println(rem);
		}
	}

}
