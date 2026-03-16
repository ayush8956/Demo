package com.nt.sbeans;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component("cEngine")
@Lazy
public class CNGEngine implements IEngine{
    
	public CNGEngine() {
		System.out.println("CNGEngine:::0-para const");
	}
	
	public void start() {
		System.out.println("CNGEngine.start()");
	}
	
	public void end() {
		System.out.println("CNGEngine.stop()");
	}
}

