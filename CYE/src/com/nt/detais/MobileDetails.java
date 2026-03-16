package com.nt.detais;

public class MobileDetails {
     String mobileName;
     int model;
     int yearYouBuy;
     int price;
	public MobileDetails(String mobileName, int model, int yearYouBuy, int price) {
		super();
		this.mobileName = mobileName;
		this.model = model;
		this.yearYouBuy = yearYouBuy;
		this.price = price;
	}
	@Override
	public String toString() {
		return "MobileDetails [mobileName=" + mobileName + ", model=" + model + ", yearYouBuy=" + yearYouBuy
				+ ", price=" + price + "]";
	}
     
     
}
