package com.cdac.SpringCore.constructordi;

public class Customer {
  int custid;
  String name;
  String phoneno;
  public Customer(int custid, String name, String phoneno) {
	super();
	this.custid = custid;
	this.name = name;
	this.phoneno = phoneno;
  }
  public Customer() {
	super();
	
  }
  @Override
  public String toString() {
	return "Customer [custid=" + custid + ", name=" + name + ", phoneno=" + phoneno + "]";
  }
}
