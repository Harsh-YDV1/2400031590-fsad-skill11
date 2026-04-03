package com.example.CourseApplication;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
	
	@Autowired
	CourseRepository cr;
	
	public void addCourse(Course c)
	{
		cr.save(c);
	}
	
	public List<Course> getAll()
	{
		return cr.findAll();
	}
	
	public Course getOne(int id)
	{
		return cr.findById(id).orElse(null);
	}
	
	public String deleteOne(int id)
	{
		cr.deleteById(id);
		return "record deleted";
	}
	
	public void update(int id, Course ob)
	{
		Course c1=cr.findById(id).orElse(null);
		c1.setCid(ob.getCid());
		c1.setCname(ob.getCname());
		c1.setCmarks(ob.getCmarks());
		cr.save(c1);
		
	}
	
}
