//package com.nt;
//
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.context.ApplicationContext;
//import org.springframework.context.ConfigurableApplicationContext;
//
//import com.nt.entity.Doctor;
//import com.nt.service.IDoctorService;
//
//@SpringBootApplication
//public class Jpa13ConnectionApplication {
//
//	public static void main(String[] args) {
//		ConfigurableApplicationContext ctx=SpringApplication.run(Jpa13ConnectionApplication.class, args);
//		 IDoctorService service=ctx.getBean("doctorService",IDoctorService.class);
//		 
//		 try {
//			 Doctor doctor=new Doctor();
//			 doctor.setDocName("raja");
//			 doctor.setSpecialization("MD-Cardio");
//			 doctor.setIncome(890000.0);
//			 
//			 String resultMsg=service.registerDoctor(doctor);
//			 System.out.println(resultMsg);
//		 }
//		 catch(Exception e) {
//			e.printStackTrace(); 
//		 }
//		 ((ConfigurableApplicationContext) ctx).close();
//
//	}
//
//}



package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.entity.Doctor;
import com.nt.service.IDoctorService;

@SpringBootApplication 
public class Jpa13ConnectionApplication {

    public static void main(String[] args) {
        
        // Directly declare as ConfigurableApplicationContext
        ConfigurableApplicationContext ctx = SpringApplication.run(Jpa13ConnectionApplication.class, args);

        IDoctorService service = ctx.getBean("doctorService", IDoctorService.class);

        try {
            Doctor doctor = new Doctor();
            doctor.setDocName("raja");
            doctor.setSpecialization("MD-Cardio");
            doctor.setIncome(890000.0);

            String resultMsg = service.registerDoctor(doctor);
            System.out.println(resultMsg);
        } 
        catch (Exception e) {
            e.printStackTrace();
        }

        // No cast needed
        ctx.close();
    }
}

