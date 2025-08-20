package javaExamples;

public class Nested_loops {

	public static void main(String[] args) {
		//nested loops for print
		/* 1234
		 * 567
		 * 89
		 * 10
		 */
//		int k=1;
		
		for (int i=0;i<4;i++) {
			
//			System.out.println("outer loop started"); 
			for(int j=1;j<=4-i;j++) {
				
//				System.out.println(k);
//				System.out.print(k);
				System.out.print(j);
				System.out.print("\t");
//				k++;
			}
			
//			System.out.println("outer loop ended");
			System.out.println("");
			
		}
		


	}

}
