package object;
class Animal{
	public void eatMethod() {
		System.out.println("eat method");
	}
	public void sleepMethod() {
		System.out.println("sleep method");
	}
}
class Lion extends Animal{
	public void lionMethod() {
		System.out.println("lion method");
	}
}
class Tiger extends Animal{
	public void tigerMethod() {
		System.out.println("tiger method");
	}
}

public class Hierarchicalinheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Lion li=new Lion();
		li.eatMethod();
		li.sleepMethod();
		li.lionMethod();
		
		
		
		Tiger ti=new Tiger();
		ti.eatMethod();
		ti.sleepMethod();
		ti.tigerMethod();

	}

}
