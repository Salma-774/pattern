package on.gensisAndDestructionOfNumber;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		int sum=0;
		while(n!=0) {
			int rm=n%10;
			sum+=rm;
			n/=10;
		}System.out.println(sum);
	}

}
