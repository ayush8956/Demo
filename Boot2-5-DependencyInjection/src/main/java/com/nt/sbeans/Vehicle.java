package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("vehicle")
public class Vehicle {
	@Autowired
	@Qualifier("eEngine")
     private IEngine engine;
     
     public Vehicle() {
    	 System.out.println("Vehical::0-para const");
     }
     
     public void journey(String sourcePlace,String destPlace) {
    	 System.out.println("Vehicle.journey()");
    	 engine.start();
    	 System.out.println("Journey started at::"+sourcePlace);
    	 System.out.println("Journey is going on......");
    	 engine.end();
    	 System.out.println("Journey stopped at::"+destPlace);
     }
}
