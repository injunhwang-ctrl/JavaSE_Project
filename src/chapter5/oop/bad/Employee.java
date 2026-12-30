package chapter5.oop.bad;

/* 
 * Employee emp = new Employee(); (X)
 * Employee mgr = new Employee(); (O)
 */

public abstract class Employee {

	private String name;
	protected double salary;

	public Employee() {
		super();
	}

	public Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}

	public String getName() {
		return this.name;
	}

	//concrete method
	public double getSalary() {
		return this.salary;
	}
	
	//abstract method
	public abstract void manageSalary(double rate);

}