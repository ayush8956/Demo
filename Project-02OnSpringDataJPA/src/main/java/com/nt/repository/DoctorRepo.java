package com.nt.repository;

import org.springframework.data.repository.CrudRepository;

import com.nt.entity.Doctor;

public interface DoctorRepo extends CrudRepository<Doctor, Integer>{
}
