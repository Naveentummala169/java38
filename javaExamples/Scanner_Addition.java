package javaExamples;

import java.util.Scanner;

public class Scanner_Addition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a,b,c;
		
		System.out.println("enter values of a & b");
		Scanner sc = new Scanner(System.in);
		a=sc.nextInt();
		b=sc.nextInt();
		c=a+b;
		
		System.out.println("addition of 2 no's:" + c);
		

	}

}
