package controlstatements;

public class Nestedif {

	public static void main(String[] args) {
		int age=21,weight=55;
		if(age>=18) 
		{
				if(weight>=50)
				{
					System.out.println("Eligible for blood donation ");
			}
		else 
		{
			System.out.println("Not eligible in weight");
		}
		}
		else {
			System.out.println("age is minor");
		}
			
	}

}
