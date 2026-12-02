package object;

public class Employee {
	String stname;
	int empId;
	String stQuali;
public void printDetails() {
	System.out.println("employee name:"+stname);
	System.out.println("employee id:"+empId);
	System.out.println("employee qualification:"+stQuali);
}
	public static void main(String[] args) {
		Employee emp1=new Employee();
		emp1.stname="jov";
		emp1.empId=101;
		emp1.stQuali="nursing";
	}

}
