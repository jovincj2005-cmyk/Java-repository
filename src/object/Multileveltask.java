package object;
class BasicAnimal{
	public void eat() {
		System.out.println("eat method");
	}
	public void sleep() {
		System.out.println("sleep method");
	}
}
	class Monkey extends BasicAnimal{
		public void jump() {
			System.out.println("jump method");
		}
		public void bite() {
			System.out.println("bite method");
		}
	}
	class Human extends Monkey{
		public void speak() {
			System.out.println("speaking");
		}
	}
	


public class Multileveltask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Human hu=new Human();
		hu.bite();
		hu.eat();
		hu.sleep();
		hu.speak();
		hu.jump();

	}

}
