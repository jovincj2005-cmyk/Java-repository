package object;
class Dog{
	public void dogMethod() {
		System.out.println("dog details:");
	}
	
}
class BabyDog extends Dog{
	public void babyMethod() {
		System.out.println("baby details:");
	}
}
class Pup extends BabyDog{
	public void pupMethod() {
		System.out.println("pup details:");
	}
}
public class Multilevelinheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Pup p=new Pup();
		p.pupMethod();
		p.babyMethod();
		p.dogMethod();

	}

}
