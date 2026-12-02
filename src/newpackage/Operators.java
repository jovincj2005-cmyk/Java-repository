package newpackage;

public class Operators {

	public static void main(String[] args) {
		// arithmetic operators- +,-,/,*,%
		System.out.println(5+9+"L"+25+30);//14L2530
		
		int a=30,b=70;
		System.out.println("value of a+b="+(a+b));
		System.out.println("value of a-b="+(a-b));
		System.out.println("value of a/b="+(a/b));
		System.out.println("value of a*b="+(a*b));
		System.out.println("value of a%b="+(a%b));
		//relational operators- ==,<,>,<=,>=,!=
		System.out.println("value of a=b"+(a==b));
		System.out.println("value of a<b"+(a<b));
		System.out.println("value of a>b"+(a>b));
		System.out.println("value of a>=b"+(a>=b));
		System.out.println("value of a<=b"+(a<=b));
		System.out.println("value of a!=b"+(a!=b));
		//assignment operators
		System.out.println("value of a+=b="+(a+=b));//a=a+b
		System.out.println("value of a-=b="+(a-=b));//a=100
		System.out.println("value of a/=b="+(a/=b));//a=30
		System.out.println("value of a*=b="+(a*=b));//a=0
		System.out.println("value of a%=b="+(a%=b));//a=0
		//logical operators- &&,||,!
		String username="nemero";
		String password="nemero123";
		System.out.println(username=="nemeroo"||password=="nemero123");
		//unary operators-++-increment by 1,-- -decrement by 1
		//post incrementx++,pre increment++x
		//ternary operator
		//variable name=condition?"exp1":"exp2"
		int c1=40,c2=20;
		String s=c1>c2?"c1 is greater":"c2 is greater";
		System.out.println(s);

	}

}
