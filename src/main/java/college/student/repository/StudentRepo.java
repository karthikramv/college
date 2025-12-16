package college.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import college.student.entity.Students;

@Repository
public interface StudentRepo extends JpaRepository<Students, Integer>{

}
