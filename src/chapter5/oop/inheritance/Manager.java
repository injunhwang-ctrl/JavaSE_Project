package chapter5.oop.inheritance;

public class Manager extends Employee {
	private String department;
	
	public Manager(String name, double salary) {
//		this.name = name;
//		this.salary = salary;
		super(name, salary);
	}
	
	public Manager (String name, double salary, String department) {
		this(name,salary);
		this.department = department;
		
	}

	public void manageSalary(double rate) {
		salary = salary + salary * (rate / 100);
		salary += 20; // 20만원 추가로 받음
	}
	
	public String getDepartment() {
		return department;
	}

}
