package testICS2606;

class Person {
	//attributes
	private String name;
	private int age;

	//constructors
	Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	Person() {

	}

	//methods
	public void showDetails() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
	}

	//setters
	public void setName(String name) {
		this.name = name;
	}

	public void setAge(int age) {
		this.age = age;
	}

	//getters
	public String getName() {
		return this.name;
	}

	public int getAge() {
		return this.age;
	}

	//override toString()
	public String toString() {
		return getName() + ", at age " + getAge();
	}

	//override .equals()
	public boolean equals(Object obj) {
		boolean result = false;
		Person p = (Person) obj;
		if (obj != null && obj instanceof Person) {
			if(this.getName().equals(p.getName()) && this.getAge() == p.getAge()) {
				result = true;
			}
		}
		return result;
	}

	//override hashCode()
	public int hashCode() {
		return getName().hashCode() ^ getAge();
	}
}
