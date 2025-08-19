package methodReference;

public class Emp {
	
	int id;
	String name;
	int age;
	
	public static boolean ref(Emp emp) {
		
		if(emp.getId() != 0 && emp.getName() != null) {
			return true;
		}
		return false;
	}
	
	public boolean ref1(Emp emp) {
		
		if(emp.getId() > 100) {
			System.out.println("next batch");
			return true;
		}
		return false;
	}
	
	public boolean ref2() {
		
		if(this.age > 10) {
			return true;
		}
		return false;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	
	

}
