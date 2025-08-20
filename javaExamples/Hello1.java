package javaExamples;

public class Hello1 {
	public void m1() {
	System.out.println("m1 is executed");
	}
	public void m2() {
		System.out.println("m2 is executed");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main method is executed");
		Hello1 h = new Hello1();
		h.m1();
		h.m2();

	}

}
