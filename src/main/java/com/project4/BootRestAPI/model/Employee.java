package com.project4.BootRestAPI.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table
public class Employee {
	@Column(name="emp_id")
	private Long eId;
	@Column(name="emp_name")
	private String eName;
	@Column(name="emp_email")
	private String eEmail;
	@Column(name="emp_phoneno")
	private Long ePhoneno;
	@Column(name="emp_salary")
	private Double eSalary;
	public Employee() {
		super();
	}
	public Employee(Long eId, String eName, String eEmail, Long ePhoneno, Double eSalary) {
		super();
		this.eId = eId;
		this.eName = eName;
		this.eEmail = eEmail;
		this.ePhoneno = ePhoneno;
		this.eSalary = eSalary;
	}
	public Long geteId() {
		return eId;
	}
	public void seteId(Long eId) {
		this.eId = eId;
	}
	public String geteName() {
		return eName;
	}
	public void seteName(String eName) {
		this.eName = eName;
	}
	public String geteEmail() {
		return eEmail;
	}
	public void seteEmail(String eEmail) {
		this.eEmail = eEmail;
	}
	public Long getePhoneno() {
		return ePhoneno;
	}
	public void setePhoneno(Long ePhoneno) {
		this.ePhoneno = ePhoneno;
	}
	public Double geteSalary() {
		return eSalary;
	}
	public void seteSalary(Double eSalary) {
		this.eSalary = eSalary;
	}
	@Override
	public String toString() {
		return "Employee [eId=" + eId + ", eName=" + eName + ", eEmail=" + eEmail + ", ePhoneno=" + ePhoneno
				+ ", eSalary=" + eSalary + "]";
	}
	

}
