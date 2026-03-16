package com.nt.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.cfgs.AppConfig;
import com.nt.sbeans.WeekDayFinder;

public class DependencyInjectionTest {

	public static void main(String[] args) {
		 System.out.println("Main Start");
		 
		 AnnotationConfigApplicationContext ctx=
				 new AnnotationConfigApplicationContext(AppConfig.class);

//       (this is use in 1.0x)		 
//		 WeekDayFinder finder= (WeekDayFinder)ctx.getBean("wdf");
		 
//		 (this is use in 2.5x)
		 WeekDayFinder finder=ctx.getBean("wdf",WeekDayFinder.class);
		 
		 
		 String msg=finder.showMessageOnDayOfTheWeek("ayush");
		 System.out.println(msg);
		 ctx.close();
		 System.out.println("main method end");
	}

}
