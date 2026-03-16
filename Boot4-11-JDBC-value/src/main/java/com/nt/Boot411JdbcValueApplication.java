package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.sbeans.Hotel;
import com.nt.sbeans.MenuItemPrices;

@SpringBootApplication
public class Boot411JdbcValueApplication {

	public static void main(String[] args) {
		ApplicationContext ctx=  SpringApplication.run(Boot411JdbcValueApplication.class, args);
		
		Hotel hotel=ctx.getBean("hotel",Hotel.class);
		System.out.println(hotel);
		
//		MenuItemPrices menu=ctx.getBean("menup",MenuItemPrices.class);
//		System.out.println(menu);
//		
		
		((ConfigurableApplicationContext)ctx).close();
	}

}
