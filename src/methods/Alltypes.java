package methods;

public class Alltypes {
	//method without return type and without parameters
	public void square() {
		int a=5,b=5;
		int c=a*a;
		System.out.println(c);

	}
	public int rectangle() {
		int a=6,b=7;
		int c=a*b;
		return c;
	}
	public void triangle(double a,int b,int c) {
		double z=a*b*c;
		System.out.println(z);
	}
	public void circle(double a,int b, int c) {
		double x=a*b*c;
		System.out.println(x);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Alltypes sqre=new Alltypes();
		sqre.square();
	System.out.println(sqre.rectangle());
	sqre.triangle(.5,6, 7);
	sqre.circle(3.14,5,8);
	

	}

}
