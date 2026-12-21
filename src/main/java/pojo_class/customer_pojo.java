package pojo_class;

public class customer_pojo {
	
private int customerId;
private String name;
private String email;
private Address_POJO address;

public customer_pojo() {
	this.customerId=customerId;
	this.name=name;
	this.email=email;
	this.address=address;
}

public int getCustomerId() {
	return customerId;
}

public void setCustomerId(int customerId) {
	this.customerId = customerId;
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

public Address_POJO getAddress() {
	return address;
}

public void setAddress(Address_POJO address) {
	this.address = address;
}

}
