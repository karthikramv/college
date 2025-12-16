package college.student.service;

import java.util.List;
import java.util.Optional;

import college.student.entity.Students;
import college.student.model.StudentModel;


public interface StudentService {
	
	Students createStudent(Students students);
	
	Optional<Students> getSingleStudent(int id);
	
	List<Students> getAllStudents();
	
	String deleteSingleStudent(int id);
	
	String deleteAllStudents();
	
	Students updateStudentDetail(int id, StudentModel studentModel);

}
