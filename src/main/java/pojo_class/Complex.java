package pojo_class;

import java.util.List;

public class Complex {
	private String orderId;
	private customer_pojo customer;
	private List<Products_POJO> products;
	private payment_pojo payment;
	private long totalAmount;
	private String orderStatus;
	
	public Complex() {
		this.orderId=orderId;
		this.customer=customer;
		this.products=products;
		this.payment=payment;
		this.totalAmount=totalAmount;
		this.orderStatus=orderStatus;
	}
	
	
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public customer_pojo getCustomer() {
		return customer;
	}
	public void setCustomer(customer_pojo customer) {
		this.customer = customer;
	}
	public List<Products_POJO> getProducts() {
		return products;
	}
	public void setProducts(List<Products_POJO> products) {
		this.products = products;
	}
	public payment_pojo getPayment() {
		return payment;
	}
	public void setPayment(payment_pojo payment) {
		this.payment = payment;
	}
	public long getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(long totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}
	
}
