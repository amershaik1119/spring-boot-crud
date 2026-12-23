package service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CreateStudentRequestDTO;
import com.example.demo.dto.CreateStudentRespDTO;
import com.example.demo.dto.UpdateStudentRequestDTO;
import com.example.demo.dto.UpdateStudentResponseDTO;
import com.example.exception.DuplicateResourceExceptionHandler;
import com.example.exception.ResourceNotFoundException;

import entity.Student;
import repository.StudentRepository;

@Service
public class StudentService {
	private StudentRepository studentRepository;
	
	public StudentService(StudentRepository studentRepository) {
		this.studentRepository=studentRepository;
	}
	
//	inserting a student 
	public CreateStudentRespDTO createStudent(CreateStudentRequestDTO createStudentRequestDTO) {
		Student student =mapToEntity(createStudentRequestDTO);
		if(emailExist(student)) {
			throw new DuplicateResourceExceptionHandler("Student with email "
					+createStudentRequestDTO.getEmail()
					+" Already Exist");
		}
		
		Student createStudentResp=studentRepository.save(student);
		return mapToDTO(createStudentResp);
	}

	//	getting one student
	public CreateStudentRespDTO getStudent(Long id) {
		Student studentResp=studentRepository
				.findByIdAndDeletedIsFalse(id)
				.orElseThrow(()->new ResourceNotFoundException("Student with id "+id+ " not found"));
		return mapToDTO(studentResp);
	}
	
//	getting all student 
	public List<CreateStudentRespDTO> getAllStudent() {
		 List<Student> studentResp=studentRepository.findByDeletedIsFalse();
		
	return studentResp.stream().map(this::mapToDTO).toList();
	}
	
//	inserting or updating a student 
	public UpdateStudentResponseDTO updateStudent(Long id, UpdateStudentRequestDTO updateStudentRequestDTO) {
		Student studentResp=studentRepository
				.findByIdAndDeletedIsFalse(id)
				.orElseThrow(()->new ResourceNotFoundException("Student with id "+id+ " not found"));
		
		studentResp.setAge(updateStudentRequestDTO.getAge());
		studentResp.setName(updateStudentRequestDTO.getName());
		studentResp.setRollNo(updateStudentRequestDTO.getRollNo());
		studentResp.setSubject(updateStudentRequestDTO.getSubject());
		studentResp.setUpdatedAt(LocalDateTime.now());
		studentResp.setDeleted(false);
		Student savedStudent= studentRepository.save(studentResp);
		return mapToUpdateDTO(savedStudent);
	}

//	deleting one student
	public void deleteStudent(Long id) {
		Student studentToBeDeleted=studentRepository
				.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("Student with id "+id+ " not found"));

		studentRepository.delete(studentToBeDeleted);
	}
//	deleting softly
	public void deleteStudentSoftly(Long id) {
		Student studentToBeDeleted=studentRepository.findByIdAndDeletedIsFalse(id)
				.orElseThrow(()->new ResourceNotFoundException("Student with id "+id+ " not found"));
		
		
		
		studentToBeDeleted.setDeleted(true);
		studentRepository.save(studentToBeDeleted);
	}
//	save data into student entity from student DTO
	private Student mapToEntity(CreateStudentRequestDTO studentRequestDTO) {
		Student student =new Student();
		
		student.setName(studentRequestDTO.getName());
		student .setAge(studentRequestDTO.getAge());
		student.setEmail(studentRequestDTO.getEmail());
		student.setRollNo(studentRequestDTO.getRollNo());
		student.setSubject(studentRequestDTO.getSubject());
		student.setCreatedAt(LocalDateTime.now());
		student.setUpdatedAt(LocalDateTime.now());
		student.setDeleted(false);
		
		return student;
	}
//	save data into student entity from student DTO
	private CreateStudentRespDTO mapToDTO(Student student) {
		CreateStudentRespDTO respDTO =new CreateStudentRespDTO();
		
		respDTO.setId(student.getId());
		respDTO.setName(student.getName());
		respDTO .setAge(student.getAge());
		respDTO.setEmail(student.getEmail());
		respDTO.setRollNo(student.getRollNo());
		respDTO.setSubject(student.getSubject());
		respDTO.setCreatedAt(student.getCreatedAt());
		respDTO.setUpdatedAt(student.getUpdatedAt());
		respDTO.setMessage("Student save successfully");
		
		return respDTO;
	}
	
	private UpdateStudentResponseDTO mapToUpdateDTO(Student student) {
		UpdateStudentResponseDTO respDTO =new UpdateStudentResponseDTO();
		
		respDTO.setId(student.getId());
		respDTO.setName(student.getName());
		respDTO .setAge(student.getAge());
		respDTO.setRollNo(student.getRollNo());
		respDTO.setSubject(student.getSubject());
		respDTO.setUpdatedAt(student.getUpdatedAt());
		respDTO.setEmail(student.getEmail());
		respDTO.setMessage("Student Updated successfully");
		return respDTO;
	}
	
//	check weather email is already exist
	private boolean emailExist(Student student) {
	return studentRepository.existsByEmail(student.getEmail());
}
}
