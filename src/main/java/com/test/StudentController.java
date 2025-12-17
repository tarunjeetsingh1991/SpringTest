package com.test;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/test")
public class StudentController 
{
	@GetMapping()
	public String testMethod()
	{
		return "<h1>This is a test method!</h1>";
	}
	
	@Autowired
	StudentService service;
	
	@GetMapping("/all")
	public List<StudentModel> getAll()
	{
		return service.getAllStudents();
	}
	
	@GetMapping("/all/{id}")
	public StudentModel getOne(@PathVariable int id)
	{
		return service.getOneById(id);
	}
	
	@PostMapping("/addOne")
	public StudentModel addOne(@RequestBody StudentModel sm)
	{
		return service.addOneStudent(sm);
	}
	
	@PostMapping("/addMany")
	public List<StudentModel> addMany(@RequestBody List<StudentModel> temp)
	{
		return service.addStudents(temp);
	}
	
	@PutMapping("/update")
	public StudentModel updateOne(@RequestBody StudentModel sm, @PathVariable int id)
	{
		return service.update(id, sm);
	}
	
	@PatchMapping("/update")
	public StudentModel partialUpdateOne(@RequestBody StudentModel sm, @PathVariable int id)
	{
		return service.partialUpdate(id, sm);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<StudentModel> deleteStudent(@PathVariable int id)
	{
		StudentModel deleted = service.delete(id);
		if (deleted != null)
	        return ResponseEntity.ok(deleted);
	    else
	        return ResponseEntity.notFound().build();
	}
	
	@GetMapping("/sortedNames")
	public List<StudentModel> getSortedNames()
	{
		return service.getSortedNames();
	}
	
	@GetMapping("/averageMarks")
	public double getAverageMarks()
	{
		return service.getAverageMarks();
	}
}
