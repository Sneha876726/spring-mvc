package com.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "employee")
public class Employee_Entity_Bean {
public Integer getEmpId() {
		return empId;
	}
	public void setEmpId(Integer empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public long getEmpMobNo() {
		return empMobNo;
	}
	public void setEmpMobNo(long empMobNo) {
		this.empMobNo = empMobNo;
	}
public Employee_Entity_Bean(Integer empId, String empName, long empMobNo) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empMobNo = empMobNo;
	}
@Id
private Integer empId;
@Column(name = "empName")
private String empName;
@Column(name = "empMobNo")
private long empMobNo;
public Employee_Entity_Bean() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Employee_Entity_Bean [empId=" + empId + ", empName=" + empName + ", empMobNo=" + empMobNo + "]";
}

}