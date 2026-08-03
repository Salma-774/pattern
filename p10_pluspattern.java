package in.boundarypattern;

public class p10_pluspattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=9;
		for(int i=1;i<=9;i++) {
			for(int j=1;j<=9;j++) {
				if(i==5||j==5) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}System.out.println();
		}

	}

}
