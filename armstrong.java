package in.armstrong;

import java.util.Scanner;

public class armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		int len=0;
		int save=n;
		int sumOfPow=0;
		while(n!=0) {
			int rm=n%10;
			len++;;
			n/=10;
		}n=save;
		while(n!=0) {
			int rm=n%10;
			sumOfPow+=Math.pow(rm, len);
			n/=10;
		}
		if(save==sumOfPow) {
			System.out.println("Armstrong");
		}
		else {
			System.out.println("Not an armstrong");
		}
	}

}
