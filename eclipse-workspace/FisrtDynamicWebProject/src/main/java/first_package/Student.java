package first_package;

import java.sql.Date;

public class Student {
	private int id;
    private String name;
    private int age;
    private Date dob2;
    private String gender;
    
    public Student() {}
    
    public Student(String name, int age, Date dob2, String gender) {
        this.name = name;
        this.age = age;
        this.dob2 = dob2;
        this.gender = gender;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public Date getDob() { return dob2; }
    public void setDob(Date dob) { this.dob2 = dob; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
}


