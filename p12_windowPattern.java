package in.boundarypattern;

public class p12_windowPattern {

	public static void main(String[] args) {
		int n=9;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==1||i==9||j==1||j==5||j==9) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}System.out.println();
		}
		// TODO Auto-generated method stub

	}

}
