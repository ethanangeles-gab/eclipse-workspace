package testICS2606;
public class TestPerson {

	public static void main(String[] args)
	{	
		Person p1 = new Person("Chris", 45);
		Person p2; 
		p2 = new Person();
		
		//p1.name = "Chris";
		//p1.age = 25;
		
		p2.setName("Chris");
		p2.setAge(45);
		
		System.out.println(p1.getName() + ", at " + p1.getAge());
		System.out.println();
		
		p2.showDetails();

		System.out.println(p1);
		System.out.println(p2.toString());
		System.out.println(p1.equals(p2));
		System.out.println(p1.hashCode());
		System.out.println(p2.hashCode());

	}

}