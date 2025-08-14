package com.hw1.model.vo;

public class Product {

	private String productId;
	private String productName;
	private String productArea;
	private int price;
	private double tax;

	public Product() {

	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public void setProductArea(String productArea) {
		this.productArea = productArea;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public void setTax(double tax) {
		this.tax = tax;
	}

	// ================= getter =============

	public String getProductId() {
		return productId;
	}

	public String getProductName() {
		return productName;
	}

	public String getproductArea() {
		return productArea;
	}

	public int getPrice() {
		return price;
	}

	public double getTax() {
		return tax;
	}

	public Product(String productId, String productName, String productArea, int price, double tax) {
		this.productId = productId;
		this.productName = productName;
		this.productArea = productArea;
		this.price = price;
		this.tax = tax;
	}

	public String information() {
		return productId + " " + productName + " " + productArea + " " + price + " " + tax;
	}
	/*
	 * public String information() { // return pName, price, brand; return 은 하나만됌.
	 * 그리고 반환형도 정할수 없음. return "pName : " + pName + ", price : " + price +
	 * ", brand:" + brand; }
	 */
}
