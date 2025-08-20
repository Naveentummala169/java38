package javaExamples;

public class NestedIfCondition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a = 10;
		int b = 40;
		
		if(a==10)
		{
			if(b==40) {
				System.out.println("a value is 10 & b value is 40");
			}
			else {
				System.out.println("else statement of second condition is executed");
			}
		}
		else {
			
			System.out.println("else statement of first condition is executed");
		}
	}

}
