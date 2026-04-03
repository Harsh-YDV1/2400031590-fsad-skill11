package com.example.CourseApplication;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Course {
	@Id
	int cid;
	String cname;
	float cmarks;
	//getters, setters, constructors, toString()
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public float getCmarks() {
		return cmarks;
	}
	public void setCmarks(float cmarks) {
		this.cmarks = cmarks;
	}
	@Override
	public String toString() {
		return "Course [cid=" + cid + ", cname=" + cname + ", cmarks=" + cmarks + "]";
	}
	public Course(int cid, String cname, float cmarks) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.cmarks = cmarks;
	}
	public Course() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	

}
