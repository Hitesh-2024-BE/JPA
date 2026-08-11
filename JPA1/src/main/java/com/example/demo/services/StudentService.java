package com.example.demo.services;

import com.example.demo.entities.Student;
import java.util.List;

public interface StudentService {

	public boolean addStudentDetails(Student std);
	public List<Student> getallStudentDetails ();  
	public Student getStudentDetails(int id);
	public boolean updateStudentDetails(int id, float marks);
	public boolean deleteStudentDetails(int id);

	
}
