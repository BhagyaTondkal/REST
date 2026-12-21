package pojo_class;

import java.util.List;

public class Complex_POJO {
private int employeeId ;
private String email ;
private long phoneno ;
private String address ;
private List<String> skills ;

public Complex_POJO() {
	this.employeeId=employeeId;
	this.email=email;
	this.phoneno=phoneno;
	this.address=address;
	this.skills=skills;
	
}

public int getEmployeeId() {
	return employeeId;
}

public void setEmployeeId(int employeeId) {
	this.employeeId = employeeId;
}
public String getEmail() {
	return email;
}

public void setEmail(String email) {
	this.email = email;
}

public long getPhoneno() {
	return phoneno;
}

public void setPhoneno(long phoneno) {
	this.phoneno = phoneno;
}

public String getAddress() {
	return address;
}

public void setAddress(String address) {
	this.address = address;
}

public List<String> getSkills() {
	return skills;
}

public void setSkills(List<String> skills) {
	this.skills = skills;
}


}
