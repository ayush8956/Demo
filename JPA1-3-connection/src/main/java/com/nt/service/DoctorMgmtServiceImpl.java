package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Doctor;
import com.nt.repository.IDoctorRepo;

@Service("doctorService")
public class DoctorMgmtServiceImpl implements IDoctorService {
     @Autowired
	private IDoctorRepo doctorRepo;
	@Override
	public String registerDoctor(Doctor doctor) {
		 System.out.println("doc id(before save) ::"+doctor.getDocid());
		 System.out.println(doctor.getSpecialization());
		 Doctor doc=doctorRepo.save(doctor);
		 return "Doctor obj is saved with id value:"+doc.getDocid();
	}
    
}
