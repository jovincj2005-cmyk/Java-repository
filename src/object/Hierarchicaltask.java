package object;
class Member{
	String name;
	int age;
	long phoneno;
	String adrress;
	int salary;
	public void printDetails() {
		System.out.println("enter name:"+name);
		System.out.println("enter age:"+age);
		System.out.println("enter phoneno:"+phoneno);
		System.out.println("enter adrress:"+adrress);
	}
}
class Employe extends Member{
	String Memberspecialisation;
	public void empMethod() {
		System.out.println("member specialisation:"+Memberspecialisation);
	}
}	
class Manager extends Member{
	String department;
	public void manaGer() {
		System.out.println("department"+department);
	}
}
public class Hierarchicaltask {

	public static void main(String[] args) {
		Employe em=new Employe();
		em.name="asin";
		em.age=32;
		em.phoneno=6635;
		em.adrress="fdre";
		em.printDetails();
		System.out.println(em.Memberspecialisation="testing");
		
		Manager ma=new Manager();
		ma.name="ani";
		ma.age=32;
		ma.phoneno=6635;
		ma.adrress="fde";
		ma.printDetails();
		System.out.println(ma.department="developer");
		
		

	}

}
