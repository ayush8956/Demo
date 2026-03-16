package com.nt.detais;

public class MyDetails {
    String FullName ;
    int age;
    String FatherName ;
    String address;
	public MyDetails(String fullName, int age, String fatherName, String address) {
		super();
		FullName = fullName;
		this.age = age;
		FatherName = fatherName;
		this.address = address;
	}
	@Override
	public String toString() {
		return "MyDetails [FullName=" + FullName + ", age=" + age + ", FatherName=" + FatherName + ", address="
				+ address + "]";
	}
    
    
    
}
