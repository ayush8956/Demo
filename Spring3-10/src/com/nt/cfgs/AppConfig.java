package com.nt.cfgs;

import java.time.LocalDate;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages ="com.nt.sbeans")
public class AppConfig {
     
	public AppConfig() {
		System.out.println("appConFig.0-param constructor");
	}
	
	@Bean(name="ldate")
	public LocalDate createLdate() {
		System.out.println( "AppConfig.createLDate");
		return LocalDate.now();
	}
	
	
}
