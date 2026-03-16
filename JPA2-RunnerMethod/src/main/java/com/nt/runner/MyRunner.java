package com.nt.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Doctor;
import com.nt.service.DoctorService;

@Component
public class MyRunner implements CommandLineRunner{
	@Autowired
	private DoctorService doctorService;
	
	@Override
	public void run(String... args) throws Exception{
		try{
			Doctor doctor = new Doctor();
			
			doctor.setDocName("Vikash Keshri");
			doctor.setSpecialization("Heart Surgeon");
			doctor.setIncome(200000d);
			
			String resMsg = this.doctorService.registerDoctor(doctor);
			
			System.out.println(resMsg);
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
}
