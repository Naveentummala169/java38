package javaExamples;
class SLI {
    public void test()    {
    System.out.println ("Hai...");
    System.out.println("parent class");
        }
    }
public class B extends SLI{
            public static void main(String [] args){
            B s= new B(); //object created for class B
            s.test();
        }
    }



