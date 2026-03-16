package com.nt.detais;

import java.util.*;
public class Test {
    public static void main(String [] args) {
    	Scanner sc=new Scanner(System.in);
    	System.out.println("Press 1 for person details");
    	System.out.println("Press 2 for mobile details");
    	System.out.println("Press 3 for watch details");
    	System.out.println("Press 4 for education details");
    	
    	int a=sc.nextInt();
    	
    	switch(a) {
    	case 1:
    		MyDetails obj1=new MyDetails("Ayush Shrirao", 23, "Rajesh Shrirao", "Anand Nagar, Morshi");
    		 System.out.println(obj1);
    		break;
    	case 2:
    		MobileDetails obj2=new MobileDetails("Samsung",48639, 2025, 120000);
    		 System.out.println(obj2);
    		break;
    	case 3:
    		WatchDetails obj3=new WatchDetails("Desial", 876547,35000, 2025);
    		 System.out.println(obj3);
    		break;
    	case 4:
    		EducationDetails obj4=new EducationDetails("PRMIT&R","Sant Gadhde baba,Amravati","CSE",'C');
    		 System.out.println(obj4);
    		break;		
    	}
    }
}
