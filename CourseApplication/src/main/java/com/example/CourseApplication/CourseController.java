package com.example.CourseApplication;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/course")
@CrossOrigin(origins = "http://localhost:5173")
public class CourseController {
	
	@GetMapping("/welcome")
	public String display()
	{
		return "Welcome to CMS";
	}
	
	@Autowired
	CourseService cs;
	
	@PostMapping("/add")
	public void addCourse(@RequestBody Course c)
	{
		cs.addCourse(c);
	}
	
	@GetMapping("/get")
	public List<Course> getAll()
	{
		return cs.getAll();
	}
	@GetMapping("/getid/{id}")
	public Course getOne(@PathVariable int id)
	{
		return cs.getOne(id);
	}

	@DeleteMapping("/delete/{id}")
	public String deleteOne(@PathVariable int id)
	{
		return cs.deleteOne(id);
	}
	@PutMapping("/update/{id}")
	public void update(@PathVariable int id, @RequestBody Course ob)
	{
		cs.update(id, ob);
	}

}

