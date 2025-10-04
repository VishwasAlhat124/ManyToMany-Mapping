package com.jka.Entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Courses {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int cid;
	@Column(name = "Course_name")
	private String cname;
	@Column(name = "Course_fees")
	private double fees;

	public Courses() {
		super();
	}

	public Courses(String cname, double fees) {
		super();
		this.cname = cname;
		this.fees = fees;
	}

	public Courses(int cid, String cname, double fees) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.fees = fees;
	}

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public String getName() {
		return cname;
	}

	public void setName(String cname) {
		this.cname = cname;
	}

	public double getFees() {
		return fees;
	}

	public void setFees(double fees) {
		this.fees = fees;
	}

	public String toString() {
		return "Course: " + getName() + " & Course fees: " + getFees() ;
	}
}
