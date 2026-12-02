package stringmethods;

public class Stringfunctions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello";
		String s1="kilo";
		String s2="milo";
		System.out.println(s+s1);
		//concat()
		System.out.println(s.concat(s1));
		//equals
		System.out.println(s.equals(s2));
		System.out.println(s.equalsIgnoreCase(s2));
		//touppercase & tolowercase
		System.out.println(s2.toUpperCase());
		System.out.println(s.toLowerCase());
		//length
		System.out.println(s2.length());
		//contains
		System.out.println(s.contains(s2));
		//trim
		String s3="   hi j";
		System.out.println(s3.trim());
		//replace
		System.out.println(s3.replace("j","jo"));
		//startswith & endswith
		System.out.println(s.startsWith("H"));
		System.out.println(s.endsWith("o"));
		//tochararray
		char[] carray=s3.toCharArray();
		for( char temp:carray) {
			System.out.println(temp);
			//split
			String e="welcome to ooty";
			String [] arr=e.split(" ");
			for(String t:arr) {
				System.out.println(t);
			}
			
		}

	}
}