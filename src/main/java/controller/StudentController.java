package controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CreateStudentRequestDTO;
import com.example.demo.dto.CreateStudentRespDTO;
import com.example.demo.dto.UpdateStudentRequestDTO;
import com.example.demo.dto.UpdateStudentResponseDTO;

import entity.Student;
import jakarta.validation.Valid;
import service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {
	private StudentService studentService;
	
	public StudentController(StudentService studentService) {
		this.studentService=studentService;
	}
	
	
	@PostMapping("/create")
	public ResponseEntity<CreateStudentRespDTO> createStudent(@Valid @RequestBody CreateStudentRequestDTO createStudentRequestDTO) {
		
		CreateStudentRespDTO createStudentResp=
				studentService.createStudent(createStudentRequestDTO);
		
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(createStudentResp);
	}
	
	@GetMapping("/get")
	public ResponseEntity getOneStudent(@RequestParam Long id) {
		CreateStudentRespDTO studentResp= studentService.getStudent(id);
		if(studentResp==null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(studentResp);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<CreateStudentRespDTO>> getAllStudent() {
		List<CreateStudentRespDTO> studentList= studentService.getAllStudent();
		
		if(studentList.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(studentList);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<UpdateStudentResponseDTO> updateStudent(@PathVariable Long id,@Valid @RequestBody UpdateStudentRequestDTO updateStudentRequestDTO) {
		
		UpdateStudentResponseDTO studentreq=studentService.updateStudent(id,updateStudentRequestDTO);
		
		if(studentreq==null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(studentreq);	
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
		Boolean isDeleted= studentService.deleteStudent(id);
		if(!isDeleted) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok("Record deleted");
	}
	
	@PatchMapping("/delete-soft/{id}")
	public ResponseEntity<String> deleteStudentSoftly(@PathVariable Long id) {
		Boolean isDeleted= studentService.deleteStudentSoftly(id);
		if(!isDeleted) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok("Record deleted");
	}
	
	
}
