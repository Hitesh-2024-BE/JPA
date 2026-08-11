package com.example.demo;

import com.example.demo.repository.StudentRepository;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.demo.entities.Student;
import com.example.demo.services.StudentService;
import com.example.demo.services.StudentServiceImpl;

@SpringBootApplication
public class Jpa1Application {

	private final StudentRepository studentRepository;

	Jpa1Application(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Jpa1Application.class, args);
		StudentService stdservice = context.getBean(StudentService.class);

		// -----------Insert operation----------------------
		Student std = new Student();
		std.setRollno(3);
		std.setMarks(45.23f);
		std.setName("Ramesh");

		boolean status = stdservice.addStudentDetails(std);
		if (status) {
			System.out.println("student inserted");
		} else {
			System.out.println("insertion failed");
		}

		// -----------select opr 1 ----------
		List<Student> stdlist = stdservice.getallStudentDetails();
		for (Student stad : stdlist) {
			System.out.println(stad.getId());
			System.out.println(stad.getMarks());
			System.out.println(stad.getName());
			System.out.println(stad.getRollno());
			System.out.println("-----------");
		}

		// -------------select opr 2------------
		Student get = stdservice.getStudentDetails(1);
		if(get!=null) {
		System.out.println(get.getId());
		System.out.println(get.getMarks());
		System.out.println(get.getName());
		System.out.println(get.getRollno());
		}
		else {
			System.out.println("not present");
		}
		
		//------------- update---------------------------
		
	boolean ge=stdservice.updateStudentDetails(2, 356f);
	if(ge) {
		System.out.println("updated");
		}
		else {
			System.out.println("not updated");
		}

	//------------------delete---------------
	boolean dell=stdservice.deleteStudentDetails(4);
	if(dell) {
		System.out.println("deleted successfully");
	}
	else {
		System.out.println("deletion unsuccessfull");
	}
	}

}
