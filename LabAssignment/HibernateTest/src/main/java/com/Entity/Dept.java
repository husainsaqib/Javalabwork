package com.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Department")
public class Dept {

    @Id
    private int deptid;
    private String deptname;
    
    

    public Dept() {
    }

    public int getDeptid() {
		return deptid;
	}

	public void setDeptid(int deptid) {
		this.deptid = deptid;
	}

	public String getDeptname() {
		return deptname;
	}

	public void setDeptname(String deptname) {
		this.deptname = deptname;
	}

	public Dept(int id, String deptname) {
        this.deptid = id;
        this.deptname = deptname;
        
    }

}