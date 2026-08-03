package on.gensisAndDestructionOfNumber;

import java.util.Scanner;

public class ProductOfDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		int pro=1;
		while(n!=0) {
			int rem=n%10;
			pro*=rem;
			n/=10;
		}System.out.println("product of digits "+pro);
	}

}
