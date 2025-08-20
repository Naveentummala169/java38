package javaExamples;

public class Dt_Var_Static {


		int b = 20;
		static int empid = 100;
		// non static methods
		public void m1() {
			
			System.out.println("m1 is executed");
			// DT var varvalue
			int a = 10;
			System.out.println(a+"is local variable");
			System.out.println(empid+"static variable");
			
		}
		public void m2() {
			System.out.println("m2 is ececuted");
			System.out.println(b+"instance variable");
			System.out.println(empid+"static variable");
		}
		public void m3() {
			
			System.out.println("m3 is executed");
			System.out.println(b+"instance variable");
		}
		public static void st() {
			
			System.out.println("static method executed");
		}


		public static void main(String[] args) {
			// TODO Auto-generated method stub
			System.out.println("main method is executed");
			
			// non static method
			Dt_Var_Static m = new Dt_Var_Static();
			m.m1();
			m.m2();
			m.m3();
			// static method
			Dt_Var_Static.st();


			

		}

	}


