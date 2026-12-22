package com.cdac.SpringCore.setterdr;

public class Address {
String city;
int houseno;
String state;
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
public int getHouseno() {
	return houseno;
}
@Override
public String toString() {
	return "Address [city=" + city + ", houseno=" + houseno + ", state=" + state + "]";
}
public void setHouseno(int houseno) {
	this.houseno = houseno;
}
public String getState() {
	return state;
}
public void setState(String state) {
	this.state = state;
}
}
