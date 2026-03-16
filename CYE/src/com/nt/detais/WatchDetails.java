package com.nt.detais;

public class WatchDetails {
    String name;
    int modelNumber;
    int Price;
    int YearYouBought;
	public WatchDetails(String name, int modelNumber, int price, int yearYouBought) {
		super();
		this.name = name;
		this.modelNumber = modelNumber;
		Price = price;
		YearYouBought = yearYouBought;
	}
	@Override
	public String toString() {
		return "WatchDetails [name=" + name + ", modelNumber=" + modelNumber + ", Price=" + Price + ", YearYouBought="
				+ YearYouBought + "]";
	}
    
    
}
