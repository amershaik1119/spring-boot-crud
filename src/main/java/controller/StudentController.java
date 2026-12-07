package controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import entity.Student;
import service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {
	private StudentService studentService;
	
	public StudentController(StudentService studentService) {
		this.studentService=studentService;
	}
	
	
	@PostMapping("/create")
	public String createStudent(@RequestBody Student student) {
		System.out.println("student controller");
		Student studentreq=studentService.createStudent(student);
		return "Student created";
	}
	
}
