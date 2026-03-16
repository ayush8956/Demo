package com.nt.sbeans;

import java.time.LocalDate;
import java.time.LocalTime;

public class WishMassageGenerator {

	private LocalTime time;
	private LocalDate date;
	
	public WishMassageGenerator(LocalTime time, LocalDate date) {
		super();
		this.time = time;
		this.date = date;
		System.out.println("wishMassageGenerater :: 2-arg constructor");
	}
	
	public String showWishMessage(String user) {
		System.out.println("WMG.sWM()::"+time+"..."+date);
		int hour=time.getHour();
		
		if(hour<12) {
			return "Good Morning:"+user;
		}
		else if (hour<16) {
			return "Good Afternoon:"+user;
		}
		else if (hour<18) {
			return "Good Afternoon:"+user;
		}
		else  {
			return "Good Night:"+user;
		}
	}
	
}
