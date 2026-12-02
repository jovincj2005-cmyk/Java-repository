package object;
abstract class Car{
	abstract public void speed();
	abstract public void mileage();
}
class Kia extends Car{

	@Override
	public void speed() {
		// TODO Auto-generated method stub
		System.out.println("kia speed");
		
	}

	@Override
	public void mileage() {
		// TODO Auto-generated method stub
		System.out.println("Kia mileage");
		
	}
	
}
class Honda extends Car{

	@Override
	public void speed() {
		// TODO Auto-generated method stub
		System.out.println("honda speed");
		
	}

	@Override
	public void mileage() {
		// TODO Auto-generated method stub
		System.out.println("honda mileage");
		
	}
	
}

public class Abstractionpg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Kia k=new Kia();
		Honda h=new Honda();
		k.speed();
		k.mileage();
		h.mileage();
		h.speed();
		

	}

}
