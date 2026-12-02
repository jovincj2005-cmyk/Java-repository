package object;

public class Constructorpg {
	int stdId;
	String stdName;
	String stdQuali;
	
	public Constructorpg(int stdId,String stdName,String stdQuali) {
		this.stdId=stdId;
		this.stdName=stdName;
		this.stdQuali=stdQuali;
	}
	public void Display() {
		System.out.println("Student id is:"+stdId);
		System.out.println("student name is:"+stdName);
		System.out.println("student qualification is:"+stdQuali);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Constructorpg co1=new Constructorpg(101,"jovin","bca");
		Constructorpg co2=new Constructorpg(102,"ovin","bba");
		co1.Display();
		co2.Display();
		
		

	}

}
