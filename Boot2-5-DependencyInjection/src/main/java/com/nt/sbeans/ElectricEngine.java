package com.nt.sbeans;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component("eEngine")
@Lazy
public class ElectricEngine implements IEngine{
     
	public ElectricEngine() {
		System.out.println("EleEngine:::0-para const");
	}
	
	public void start() {
		System.out.println("EleEngine.start()");
	}
	
	public void end() {
		System.out.println("EleEngine.stop()");
	}
}
