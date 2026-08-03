package in.fusionpattern;

public class borderRhombus {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=4;j++) {
				if(i+j==5) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}for(int j=1;j<=4;j++) {
				if(i==j+1) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
				
			}
			System.out.println();
		}for(int i=1;i<=3;i++) {
			
			for(int j=1;j<=3;j++) {
				if(i+1==j) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}for(int j=1;j<=3;j++) {
				if(i+j==4) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
				
			}
			System.out.println();
		}
	}

}
