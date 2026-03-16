package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.dao.IEmployeeDAO;

@Service("empService")
public class EmployeeServiceImpl implements IEmployeeService{
  @Autowired
  private IEmployeeDAO dao;
  
  public List<Employee> fetchAllEmployeesByDesgs(String desg1,
		                                         String desg2,
		                                         String desg3)throws Exception{
	  List<Employee>list=dao.getEmployeeByDesgs(desg1,desg2,desg3){
		 return list;
	  }
  }
}
