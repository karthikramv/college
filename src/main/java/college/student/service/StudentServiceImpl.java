package college.student.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import college.student.entity.Students;
import college.student.model.StudentModel;
import college.student.repository.StudentRepo;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	private StudentRepo studentRepo;
	
	@Override
	public Students createStudent(Students students) {
		return studentRepo.save(students);
	}

	@Override
	public Optional<Students> getSingleStudent(int id) {
		return studentRepo.findById(id);
	}

	@Override
	public List<Students> getAllStudents() {
		return studentRepo.findAll();
	}

	@Override
	public String deleteSingleStudent(int id) {
		studentRepo.deleteById(id);
		
		return "student id:" + id + ", delete suceessfully";
	}

	@Override
	public String deleteAllStudents() {
		studentRepo.deleteAll();
		return "All student info delete successfully";
	}

	@Override
	public Students updateStudentDetail(int id, StudentModel studentModel) {
		
		Optional<Students> byId = studentRepo.findById(id);
		if (byId.isPresent()) {
			Students students2 = byId.get();
			String phoneNumber = studentModel.getPhoneNumber();
			
			students2.setPhoneNumber(phoneNumber);
		return studentRepo.save(students2);
			
			
		}
		
		return null;
	}

}
