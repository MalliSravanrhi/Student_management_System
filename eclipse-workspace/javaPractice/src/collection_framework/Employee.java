package collection_framework;

public class Employee {
	private int emp_id;
	private String emp_name;
	private int emp_age;
	private double emp_sal;
	
	public Employee(int emp_id, String emp_name, int emp_age, double emp_sal) {
		
		this.emp_id = emp_id;
		this.emp_name = emp_name;
		this.emp_age = emp_age;
		this.emp_sal = emp_sal;
	}

	@Override
	public String toString() {
		return "Employee [emp_id=" + emp_id + ", emp_name=" + emp_name + ", emp_age=" + emp_age + ", emp_sal=" + emp_sal
				+ "]";
	}

	public String getEmp_name() {
		return emp_name;
	}

	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}

	public int getEmp_age() {
		return emp_age;
	}

	public void setEmp_age(int emp_age) {
		this.emp_age = emp_age;
	}

	public double getEmp_sal() {
		return emp_sal;
	}

	public void setEmp_sal(double emp_sal) {
		this.emp_sal = emp_sal;
	}

	public int getEmp_id() {
		return emp_id;
	}
	
	
	

}
