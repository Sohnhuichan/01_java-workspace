package com.kh.chap01_beforeVSafter.before.movdel.vo;

public class SmartPhone {
	private String brand;
	private String pCode;
	private String pName;
	private int price;
	private String mobileAgency;
	
	public SmartPhone() {}
	
	public SmartPhone(String brand, String pCode, String pName, int price, String mobileAgency ) {
		this.brand = brand;
		this.pCode = pCode;
		this.pName = pName;
		this.price = price;
		this.mobileAgency = mobileAgency;
	}
	
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public String getBrand() {
		return brand;
	}
	
	public void setpCode(String pCode) {
		this.pCode = pCode;
	}
	
	public String getpCode() {
		return pCode;
	}
	
	public void setPrice(int price) {
		this.price = price;
	}
	
	public int getPrice() {
		return price;
	}
	
	public void SetMobileAgency(String mobileAgency) {
		this.mobileAgency = mobileAgency;
	}
	
	public String mobileAgency() {
		return mobileAgency;
	}
	
	public String information() {
		return "brand : " + brand + "pCode : " + pCode + "price : " + price + "mobileAgency : " + mobileAgency;
	}
}
