package object;

public class Methodoverloading {
	public void add() {
		int a=20,b=10;
		int f=a+b;
		System.out.println(f);
	}
	public void add(int a,int b) {
		int c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b,int c) {
		int d=a+b+c;
		System.out.println(d);
	}
	public void add(double a,double b) {
		double e=a+b;
		System.out.println(e);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		Methodoverloading ob=new Methodoverloading();
		ob.add();
		ob.add(3, 6);
		ob.add(4.3, 4.4);
		ob.add(3, 5, 6);

	}

}
