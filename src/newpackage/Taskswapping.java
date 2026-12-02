package newpackage;

public class Taskswapping {

	public static void main(String[] args) {
		int a=30,b=40;
		a+=b;//a=70
		b=a-b;//70-30=40
		a=a-b;//70-40=30
		System.out.println(a);
		System.out.println(b);
		
		//with temporary variable
		 int c=a;
		 System.out.println("value of a="+(a=b));
		 System.out.println("value of b="+(b=c));

	}

}
