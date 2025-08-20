package javaExamples;
class A {
int a=10;
int b=20;
public void m1() {
System.out.println("M1 executed");
}
}
class A1 extends A {
int x=40;
int y=50;
public void m2() {
System.out.println("M2 executed");
System.out.println(a+b);
}
}
public class C extends A1{
public void m3() {
System.out.println("M3 executed");
System.out.println(x+y); //class B
System.out.println(a+b); //class A
}
public static void main(String args[]) {
    C obj = new C();
    obj.m1();
    obj.m2();
    obj.m3();
}
}
