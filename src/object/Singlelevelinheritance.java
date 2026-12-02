package object;
class Parent{
	
	public void famName() {
		System.out.println("family name:");
	}
}
class Child extends Parent{
	public void instaDetails() {
		System.out.println("insta profile details:");
	}
}

public class Singlelevelinheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child ob=new Child();
		ob.famName();
		ob.instaDetails();

	}

}
