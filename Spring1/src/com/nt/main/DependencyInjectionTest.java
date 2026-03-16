package com.nt.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbeans.WishMassageGenerator;

public class DependencyInjectionTest {
 
	public static void main(String [] args) {
		FileSystemXmlApplicationContext ctx=
				new FileSystemXmlApplicationContext("src/com/nt/cfgs/applicationContext.xml");
		
//  1)	Object obj=ctx.getBean("wmg");
//		WishMassageGenerator generator=(WishMassageGenerator)obj;
		
//	2)	WishMassageGenerator generator=(WishMassageGenerator)ctx.getBean("wmg");
		
//	3)
        WishMassageGenerator generator=ctx.getBean("wmg",WishMassageGenerator.class);
		String msg=generator.showWishMessage("ayush");
		System.out.println("result:"+msg);
		ctx.close();
	}
}
