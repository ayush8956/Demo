package com.nt.service;

public interface IEmployeeService {
    public List<Employee> fetchAllEmployeeByDesgs(String desg1,
    		                                      String desg2,
    	                                        	String desg3)throws Exception;
}
