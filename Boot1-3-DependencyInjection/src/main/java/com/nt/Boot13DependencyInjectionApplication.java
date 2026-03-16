package com.nt;

import java.lang.module.Configuration;
import java.time.LocalDate;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nt.sbeans.SeasionFinder;

@SpringBootApplication
public class Boot13DependencyInjectionApplication {
	
	@Bean(name="dt")
	public LocalDate createLD() {
		return LocalDate.now();
	}

	public static void main(String[] args) {
		ApplicationContext ctx=SpringApplication.run(Boot13DependencyInjectionApplication.class, args);
		 SeasionFinder finder=ctx.getBean("sf",SeasionFinder.class);
		 String result=finder.findSeasonFinder();
		 System.out.println("Season name::"+result);
		( (ConfigurableApplicationContext) ctx).close();
	}

}
