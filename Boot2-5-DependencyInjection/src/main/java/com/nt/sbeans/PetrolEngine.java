package com.nt.sbeans;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component("pEngine")
@Lazy
public class PetrolEngine implements IEngine{
    
	public PetrolEngine() {
		System.out.println("PetrolEngine:::0-para const");
	}
	
	public void start() {
		System.out.println("PetrolEngine.start()");
	}
	
	public void end() {
		System.out.println("PetrolEngine.stop()");
	}
}
