package javaExamples;
abstract class Bank{
	
	abstract void debit();
	abstract void credit();
}
class Axis extends Bank {
	
	public void debit() {
		
		System.out.println("Axis debit");
	}
	public void credit() {
		
		System.out.println("Axis credit ");
	}
}
public class TestBank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Axis ax = new Axis();
		ax.credit();
		ax.debit();

	}

}


//package javaExamples;
//abstract class Bike{  
//  abstract void run();  
//}  
//class Honda4 extends Bike{  
//void run(){
//	System.out.println("running safely");}
//}
//
//public class TestBike{
//	
//
//public static void main(String args[]){  
// Bike obj = new Honda4();  
// obj.run();  
//}  
//}  
