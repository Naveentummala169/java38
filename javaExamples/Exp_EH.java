package javaExamples;

public class Exp_EH {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		try {
//			
//			int i = 10/0;
//			System.out.println(i);
//		}
//		catch(Exception e) {
//			
//			System.out.println(e);
//		}
		
		try {
			
			int a[] = {10,20,30,40,50,60,70};
			System.out.println(a[9]);
		}
		catch(Exception e) {
			
			System.out.println(e);
		}

	}

}
