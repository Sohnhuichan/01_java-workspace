package com.kh.chap01_poly.part02_electronic.model.vo;

public class Laptop extends Electronic{
	private int usbPort;
	
	public Laptop() {}
	
	public Laptop(String brand, String name, int price, int usbPort) {
		super(brand, name, price);
		this.usbPort = usbPort;
	}
	
	public int getUsbPort() {
		return usbPort;
	}
	public void setUsbPort(int usbPort) {
		this.usbPort = usbPort;
	}
	
	@Override
	public String toString() {
		return super.toString() + ", usbPort : " + usbPort;
	}
}