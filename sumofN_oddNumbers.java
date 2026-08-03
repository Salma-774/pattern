package in.successiveCalculation;

import java.util.Scanner;

public class sumofN_oddNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		int sum=0;
		for(int i=1;i<2*n;i+=2) {
			sum+=i;
		}System.out.println("sum is "+sum);
	}

}
