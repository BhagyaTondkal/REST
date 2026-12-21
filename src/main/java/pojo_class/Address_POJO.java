package pojo_class;

public class Address_POJO {
	private String city;
	private String state;
	

	public Address_POJO(String city,String state) {
		this.city=city;
		this.state=state;	
	}
	
	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
	}


	public String getState() {
		return state;
	}


	public void setState(String state) {
		this.state = state;
	}
	
	

}
