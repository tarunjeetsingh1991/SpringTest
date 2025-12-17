package com.test;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class StudentService 
{
	
	List<StudentModel> list =  new ArrayList<>(Arrays.asList(
				new StudentModel(1,"Tarunjeet","Computer Engineer",99.99),
				new StudentModel(2,"Gurchintan","Architect",92.40),
				new StudentModel(3,"Japneet","Psychology",93.48),
				new StudentModel(4,"Inderjit","English",94.50)
			));
	
	public List<StudentModel> getAllStudents()
	{
		return list;
	}
	
	public StudentModel getOneById(int id)
	{
		return list.stream().filter(s -> s.getId() == id).findFirst().orElse(null);
	}
	
	public StudentModel addOneStudent(StudentModel st)
	{
		list.add(st);
		return st;
	}
	
	public List<StudentModel> addStudents(List<StudentModel> temp)
	{
		list.addAll(temp);
		return list;
	}
	
	/*
	public StudentModel update(int id, StudentModel temp)
	{
		for(StudentModel sm : list)
		{
			if(sm.getId() == id)
			{
				sm.setName(temp.getName());
				sm.setDescription(temp.getDescription());
				sm.setMarks(temp.getMarks());
				
				return sm;
			}
		}
		return null;
	}
	*/
	
	public StudentModel update(int id, StudentModel temp)
	{
		return list.stream()
				.filter(s -> s.getId() == id)
				.findFirst()
				.map(s -> {
					s.setName(temp.getName());
					s.setDescription(temp.getDescription());
		            s.setMarks(temp.getMarks());
		            return s;
				}).orElse(null);
	}
	
	public StudentModel delete(int id) 
	{
	    StudentModel deletedStudent = list.stream()
	        .filter(sm -> sm.getId() == id)
	        .findFirst()
	        .orElse(null);

	    if (deletedStudent != null) 
	    {
	        list.remove(deletedStudent);
	    }
	    return deletedStudent;
	}
	
	public StudentModel partialUpdate(int id, StudentModel temp)
	{
		for(StudentModel sm : list)
		{
			if(sm.getId() == id)
			{
				if(temp.getName() != null)
					sm.setName(temp.getName());
				if(temp.getDescription() != null)
					sm.setDescription(temp.getDescription());
				if(temp.getMarks() != 0)
					sm.setMarks(temp.getMarks());
				
				return sm;
			}
		}
		return null;
	}
	
	/*
	public StudentModel partialUpdate(int id, StudentModel temp) {
	    return list.stream()
	        .filter(s -> s.getId() == id)
	        .findFirst()
	        .map(s -> {
	            if (temp.getName() != null)
	                s.setName(temp.getName());
	            if (temp.getDescription() != null)
	                s.setDescription(temp.getDescription());
	            if (temp.getMarks() != 0)
	                s.setMarks(temp.getMarks());
	            return s; // return the updated student
	        })
	        .orElse(null); // if no match found
	}
	*/
	
	List<StudentModel> sortedName = list.stream()
								.sorted((s1,s2) -> s1.getName().compareTo(s2.getName()))
								.collect(Collectors.toList());
	
	public List<StudentModel> getSortedNames()
	{
		return sortedName;
	}
	
	/*
	public double getAverageMarks() 
	{
	    double sum = 0.0;
	    int count = 0;

	    for (StudentModel s : list) 
	    {
	        sum += s.getMarks();
	        count++;
	    }

	    return count == 0 ? 0.0 : sum / count;
	}
	*/
	public double getAverageMarks() {
	    return list.stream()
	            .mapToDouble(StudentModel::getMarks)
	            .average()
	            .orElse(0.0);
	}



}
