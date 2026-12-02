package object;
class Parents{
	public void job() {
		System.out.println("Doctor");
	}
	public void edu() {
		System.out.println("mbbs");
	}
}
class Son extends Parents{

	@Override
	public void job() {
		// TODO Auto-generated method stub
		System.out.println("painter");
	}

	@Override
	public void edu() {
		// TODO Auto-generated method stub
		System.out.println("btech");
	}
	
}

public class Methodoverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Son ob=new Son();
		ob.edu();
		ob.job();

	}

}
