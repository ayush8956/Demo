package com.nt.sbeans;

import java.sql.Date;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("wdf")
public class WeekDayFinder {
	
	@Autowired
	private LocalDate date;
	
	public WeekDayFinder() {
		System.out.println("weekdatfinder.0-param constructor");
	}
	
	public String showMessageOnDayOfTheWeek(String user) {
		System.out.println("showMessage()");
		
		int wno=date.getDayOfWeek().getValue();
		
		 
		if(wno>=1 && wno<=5) return "Work Hard ::"+user;
		else return "Relex ::"+user;
	}

}
