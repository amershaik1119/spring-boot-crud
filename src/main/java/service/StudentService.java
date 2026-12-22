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
		student.setDeleted(false);
		student.setCreatedAt(LocalDateTime.now());
		student.setUpdatedAt(LocalDateTime.now());
		
		Student createStudentResp=studentRepository.save(student);
		return mapToDTO(createStudentResp);
	}

	//	getting one student
	public CreateStudentRespDTO getStudent(Long id) {
		Optional<Student> studentResp=studentRepository.findByIdAndDeletedIsFalse(id);
		if(studentResp.isPresent()) {
			return mapToDTO(studentResp.get());
		}
	return null;
	}
//	getting all student 
	public List<CreateStudentRespDTO> getAllStudent() {
		 List<Student> studentResp=studentRepository.findByDeletedIsFalse();
		
	return studentResp.stream().map(this::mapToDTO).toList();
	}
	
//	inserting or updating a student 
	public UpdateStudentResponseDTO updateStudent(Long id, UpdateStudentRequestDTO updateStudentRequestDTO) {
		Optional<Student> studentResp=studentRepository.findByIdAndDeletedIsFalse(id);
		if(studentResp.isEmpty()) {
			return null;
		}
		Student studentToSave=studentResp.get();
		
		studentToSave.setAge(updateStudentRequestDTO.getAge());
		studentToSave.setName(updateStudentRequestDTO.getName());
		studentToSave.setRollNo(updateStudentRequestDTO.getRollNo());
		studentToSave.setSubject(updateStudentRequestDTO.getSubject());
		studentToSave.setUpdatedAt(LocalDateTime.now());
		studentToSave.setDeleted(false);
		Student savedStudent= studentRepository.save(studentToSave);
		return mapToUpdateDTO(savedStudent);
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
//	save data into student entity from student DTO
	private Student mapToEntity(CreateStudentRequestDTO studentRequestDTO) {
		Student student =new Student();
		
		student.setName(studentRequestDTO.getName());
		student .setAge(studentRequestDTO.getAge());
		student.setEmail(studentRequestDTO.getEmail());
		student.setRollNo(studentRequestDTO.getRollNo());
		student.setSubject(studentRequestDTO.getSubject());
		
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
}
