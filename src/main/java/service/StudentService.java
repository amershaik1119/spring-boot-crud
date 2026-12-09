package service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import entity.Student;
import repository.StudentRepository;

@Service
public class StudentService {
	private StudentRepository studentRepository;
	
	public StudentService(StudentRepository studentRepository) {
		this.studentRepository=studentRepository;
	}
	
//	inserting a student 
	public Student createStudent(Student studentReq) {
		studentReq.setDeleted(false);
		Student student=studentRepository.save(studentReq);
		return student;
	}
//	getting one student
	public Student getStudent(Long id) {
		Optional<Student> studentResp=studentRepository.findByIdAndDeletedIsFalse(id);
		if(studentResp.isPresent()) {
			return studentResp.get();
		}
	return null;
	}
//	getting all student 
	public List<Student> getAllStudent() {
		 List<Student> studentResp=studentRepository.findByDeletedIsFalse();
		
	return studentResp;
	}
	
//	inserting or updating a student 
	public Student updateStudent(Long id, Student student) {
		Optional<Student> studentResp=studentRepository.findByIdAndDeletedIsFalse(id);
		if(studentResp.isEmpty()) {
			return null;
		}
		Student studentToSave=studentResp.get();
		studentToSave.setAge(student.getAge());
		studentToSave.setEmail(student.getEmail());
		studentToSave.setName(student.getName());
		studentToSave.setRollNo(student.getRollNo());
		studentToSave.setSubject(student.getSubject());
		student.setDeleted(false);
		return studentRepository.save(studentToSave);
	}
//	deleting one student
	public Boolean deleteStudent(Long id) {
		Boolean isStudent=studentRepository.existsById(id);
		if(!isStudent) {
			return false;
		}
		studentRepository.deleteById(id);
		return true;
	}
//	deleting softly
	public Boolean deleteStudentSoftly(Long id) {
		Optional<Student> existingStudent=studentRepository.findByIdAndDeletedIsFalse(id);
		if(existingStudent.isEmpty()) {
			return false;
		}
		
		Student studentToSave= existingStudent.get();
		studentToSave.setDeleted(true);
		studentRepository.save(studentToSave);
		return true;
	}
}
