package Workshop6;

public class Main {

	public static void main(String[] args) {
		Main m= new Main();
		m.studentInfo();
		
	}
	public void studentInfo() {
		Student s = new Student();
		
		System.out.println("The name is: "+ s.name);
		System.out.println("The age is: "+ s.age);
		System.out.println("The module is: "+ s.module);
	}

}
