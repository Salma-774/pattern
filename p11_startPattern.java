package in.boundarypattern;

public class p11_startPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=9;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==j||i==5||j==5) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}System.out.println();
		}

	}

}
