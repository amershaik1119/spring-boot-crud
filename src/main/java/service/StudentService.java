package service;

import org.springframework.stereotype.Service;

import entity.Student;
import repository.StudentRepository;

@Service
public class StudentService {
	private StudentRepository studentRepository;
	
	public StudentService(StudentRepository studentRepository) {
		this.studentRepository=studentRepository;
	}
	public Student createStudent(Student studentReq) {
		System.out.println("student service");
		Student student=studentRepository.saveStudent(studentReq);
		System.out.println("exiting service");
		return student;
	}
}
