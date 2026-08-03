package in.successiveCalculation;

import java.util.Scanner;

public class power {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		System.out.println("enter b number");
		int b=sc.nextInt();
		int pow=1;
		for(int i=1;i<=b;i++) {
			pow*=a;
		}System.out.println("a power b is "+pow);
	}

}
