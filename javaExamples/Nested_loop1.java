package javaExamples;

public class Nested_loop1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//nested loops for print
				/* 1
				 * 2 3
				 * 4 5 6
				 * 7 8 9 10
				 */
//				int k=1;
				
				for (int i=1;i<5;i++) {
					
//					System.out.println("outer loop started"); 
					for(int j=1;j<=i;j++) {
						
//						System.out.println(k);
//						System.out.print(k);
						System.out.print(j);
						System.out.print("\t");
//						k++;
					}
					
//					System.out.println("outer loop ended");
					System.out.println("");

	}


	}
}
