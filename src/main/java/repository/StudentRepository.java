package repository;

import org.springframework.stereotype.Repository;

import entity.Student;

@Repository
public class StudentRepository {

	public Student saveStudent(Student studentReq) {
		System.out.println("inside student repo");
		return null;
	}
}
