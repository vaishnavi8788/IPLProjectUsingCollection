package com.tka.PlayersUsingHashMapProject;

public class Players {
private  int jrno;
private String name;
private String role;
public Players() {
	super();
}
public Players(int jrno, String name, String role) {
	super();
	this.jrno = jrno;
	this.name = name;
	this.role = role;
}
public int getJrno() {
	return jrno;
}
public void setJrno(int jrno) {
	this.jrno = jrno;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getRole() {
	return role;
}
public void setRole(String role) {
	this.role = role;
}
@Override
public String toString() {
	return "Players [jrno=" + jrno + ", name=" + name + ", role=" + role + "]";
}

}
