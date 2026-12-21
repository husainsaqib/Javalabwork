package com.Entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name="employee")
public class Emp {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int empid;
    private String empname;
    private String email;
   

    public Emp(String empname, String email) {
        this.empname = empname;
        this.email = email;
    }
    
	public Emp(int empid, String empname, String email) {
		
		this.empid = empid;
		this.empname = empname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getEmpid() {
		return empid;
	}

	public void setEmpid(int empid) {
		this.empid = empid;
	}

	public String getEmpname() {
		return empname;
	}

	public void setEmpname(String empname) {
		this.empname = empname;
	}
    
	
}
