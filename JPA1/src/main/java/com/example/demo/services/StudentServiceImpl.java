package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository studentRepository;

	// ===========Insert ----------
	@Override
	public boolean addStudentDetails(Student std) {
		boolean status = false;
		try {
			studentRepository.save(std);
			status = true;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	// --------------- select 1---------
	@Override
	public List<Student> getallStudentDetails() {
		return studentRepository.findAll();

	}

	// ------------------selcet 2---------------
	@Override
	public Student getStudentDetails(int id) {
		Optional<Student> optional = studentRepository.findById(id);
		if (optional.isPresent()) {
			return optional.get();

		} else {
			return null;
		}
	}

	// ---------Update---------------
	@Override
	public boolean updateStudentDetails(int id, float marks) {
		Student st = getStudentDetails(id);
		if (st != null) {
			st.setMarks(marks);
			studentRepository.save(st);
			return true;
		}
		else {
			return false;
		}
	}

	//--------------delete---------------
	@Override
	public boolean deleteStudentDetails(int id) {
		Student s = getStudentDetails(id);
		if(s!= null) {
			studentRepository.deleteById(id);
			return true;
		}
		else {

		return false;}
	}

}
