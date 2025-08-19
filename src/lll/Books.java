package lll;

public class Books {

	private int id;
	private String name;
	private int salary;
	
	
	
	public Books(int i, String string, int j) {
		
		this.setId(i);
		this.setName(string);
		this.setSalary(j);
	}

	
	@Override
	public String toString() {
		return "Books [id=" + id + ", name=" + name + ", salary=" + salary + "]";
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
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
}
