package com.nt.detais;

public class EducationDetails {
     String  ClgName;
     String UniversityName;
     String Branch;
     Character section;
	public EducationDetails(String clgName, String universityName, String branch, Character section) {
		super();
		ClgName = clgName;
		UniversityName = universityName;
		Branch = branch;
		this.section = section;
	}
	@Override
	public String toString() {
		return "EducationDetails [ClgName=" + ClgName + ", UniversityName=" + UniversityName + ", Branch=" + Branch
				+ ", section=" + section + "]";
	}
     
     
}
