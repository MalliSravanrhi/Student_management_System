package Student_Management_System;


//java bean class
public class Student1 {
	private int id;
	private String name;
	private int age;
	private long MobileNumber;
	
	public Student1(int id, String name, int age, long mobileNumber) {
		
		this.id = id;
		this.name = name;
		this.age = age;
		MobileNumber = mobileNumber;
	}
	
	
	@Override
	public String toString() {
		return "Student1 [id=" + id + ", name=" + name + ", age=" + age + ", MobileNumber=" + MobileNumber + "]";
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
	public long getMobileNumber() {
		return MobileNumber;
	}
	public void setMobileNumber(long mobileNumber) {
		MobileNumber = mobileNumber;
	}
	public int getId() {
		return id;
	}
	
 
}
