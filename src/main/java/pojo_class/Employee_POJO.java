package pojo_class;

import java.util.List;

public class Employee_POJO {
	private String empoyeeid;
	private String name;
	private String email;
	private String department;
	private int salary;
	private List<String> Address;
	private List<String> skills;

public Employee_POJO(String empoyeeid,String name,String email,String department,int salary,List<String> Address, List<String> skills) {
	
		this.empoyeeid=empoyeeid;
		this.name=name;
		this.email=email;
		this.department=department;
		this.salary =salary;
		this.Address=Address;
		this.skills=skills;		
	}
public String getEmpoyeeid() {
	return empoyeeid;
}

public void setEmpoyeeid(String empoyeeid) {
	this.empoyeeid = empoyeeid;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public String getEmail() {
	return email;
}

public void setEmail(String email) {
	this.email = email;
}

public String getDepartment() {
	return department;
}

public void setDepartment(String department) {
	this.department = department;
}

public int getSalary() {
	return salary;
}

public void setSalary(int salary) {
	this.salary = salary;
}

public List<String> getAddress() {
	return Address;
}

public List<String> getSkills() {
	return skills;
}

public void setSkills(List<String> skills) {
	this.skills = skills;
}

public void setAddress(List<String> string, String string2) {
	Address = string;
	
}


	
}


