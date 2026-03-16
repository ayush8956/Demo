package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Doctor;
import com.nt.repository.DoctorRepo;

@Service("doctorService")
public class DoctorServiceImpl implements DoctorService{
	@Autowired
	private DoctorRepo doctorRepo;
	
	@Override
	public String registerDoctor(Doctor doctor){
		System.out.println("Doctor id before save: " + doctor.getDocId());
		Doctor doc = this.doctorRepo.save(doctor);
		return "Doctor object is saved with id value: " + doc.getDocId();
	}
}
