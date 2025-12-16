package college.student.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import college.student.entity.Students;
import college.student.model.StudentModel;
import college.student.service.StudentService;

@RestController
@RequestMapping ("/api/students")
public class StudentController {

	@Autowired
	private StudentService studentService;
	
	
	@PostMapping("/")
	public ResponseEntity<Students> createStudentInfo(@RequestBody Students students) {
		Students student = studentService.createStudent(students);
		return new ResponseEntity<Students>(student, HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Optional<Students>> getSingleStudent(@PathVariable ("id") int id) {
		Optional<Students> singleStudent = studentService.getSingleStudent(id);
		if (singleStudent.isPresent()) {
			return new ResponseEntity<Optional<Students>>(singleStudent, HttpStatus.OK);
		}
		
		return new ResponseEntity<Optional<Students>>(singleStudent, HttpStatus.NO_CONTENT);
	}
	
	
	@GetMapping("/")
	public ResponseEntity<List<Students>> getAllStudentInfo() {
		List<Students> allStudents = studentService.getAllStudents();
		if (!allStudents.isEmpty()) {
			return new ResponseEntity<List<Students>>(allStudents, HttpStatus.OK);
		}
		return new ResponseEntity<List<Students>>(allStudents, HttpStatus.NO_CONTENT);
	}
	
	@DeleteMapping("/{id}")
	public String deleteSingleStudent(@PathVariable ("id") int id) {
		return studentService.deleteSingleStudent(id);
	}
	
	@DeleteMapping("/")
	public String deleteAllStudent() {
		return studentService.deleteAllStudents();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Students> updateStudentInfo(@PathVariable ("id") int id, @RequestBody StudentModel studentModel) {
		Students updateStudentDetail = studentService.updateStudentDetail(id, studentModel);	
		return new ResponseEntity<Students>(updateStudentDetail, HttpStatus.OK);
		
		
	}
	
	
}
