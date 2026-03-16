package com.nt.sbeans;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("cf")
public class SeasonFinder {
    private LocalDate date;
    
    
    // the simple name of bean is object
    
    public SeasonFinder() {
    	System.out.println("0-arg constructor");
    }
    
    @Autowired
    public void setDate(LocalDate date) {
    	System.out.println("setter method of date");
    	this.date=date;
    }
    public String showSeasonName() {
    	System.out.println("SeasonFinder.showSeasonName");
    	int month=date.getMonthValue();
    	if(month>=3 && month<=6) {
    		return "Summer season";
    	}
    	else if(month>=7 && month<=10) {
    		return "Rainy season";
    	}
    	else {
        		return "Summer season";
        	}
    }
}
