package object;

public class Exceptionhandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a=10,b=0;
			int c=a/b;
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("hell");

	}

}
