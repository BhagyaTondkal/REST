package pojo_class;

import java.util.List;

public class ORDER_POJO {
	private String orderid;
	private String customername;
	private String paymentmethod;
	private int totalamout;
	private List<Products_POJO> Products;
	
	public ORDER_POJO() {
		this.orderid=orderid;
		this.customername=customername;
		this.paymentmethod=paymentmethod;
		this.totalamout=totalamout;
		this.Products=Products;	
	}
	public String getOrderid() {
		return orderid;
	}

	public void setOrderid(String orderid) {
		this.orderid = orderid;
	}

	public String getCustomername() {
		return customername;
	}

	public void setCustomername(String customername) {
		this.customername = customername;
	}

	public String getPaymentmethod() {
		return paymentmethod;
	}

	public void setPaymentmethod(String paymentmethod) {
		this.paymentmethod = paymentmethod;
	}

	public int getTotalamout() {
		return totalamout;
	}

	public void setTotalamout(int totalamout) {
		this.totalamout = totalamout;
	}

	public List<Products_POJO> getProducts() {
		return Products;
	}

	public void setProducts(List<Products_POJO> products) {
		Products = products;
	}	
}
